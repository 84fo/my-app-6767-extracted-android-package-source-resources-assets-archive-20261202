package backtraceio.library;

import android.content.Context;
import backtraceio.library.BacktraceDatabase;
import backtraceio.library.base.BacktraceBase;
import backtraceio.library.breadcrumbs.BacktraceBreadcrumbs;
import backtraceio.library.common.FileHelper;
import backtraceio.library.common.TypeHelper;
import backtraceio.library.common.serialization.DebugHelper;
import backtraceio.library.enums.UnwindingMode;
import backtraceio.library.enums.database.RetryBehavior;
import backtraceio.library.events.OnServerResponseEventListener;
import backtraceio.library.events.OnSuccessfulBreadcrumbAddEventListener;
import backtraceio.library.interfaces.Api;
import backtraceio.library.interfaces.Breadcrumbs;
import backtraceio.library.interfaces.Database;
import backtraceio.library.interfaces.DatabaseContext;
import backtraceio.library.interfaces.DatabaseFileContext;
import backtraceio.library.interfaces.NativeCommunication;
import backtraceio.library.logger.BacktraceLogger;
import backtraceio.library.models.BacktraceAttributeConsts;
import backtraceio.library.models.BacktraceData;
import backtraceio.library.models.BacktraceResult;
import backtraceio.library.models.database.BacktraceDatabaseRecord;
import backtraceio.library.models.database.BacktraceDatabaseSettings;
import backtraceio.library.models.json.BacktraceAttributes;
import backtraceio.library.models.json.BacktraceReport;
import backtraceio.library.models.nativeHandler.CrashHandlerConfiguration;
import backtraceio.library.models.types.BacktraceResultStatus;
import backtraceio.library.nativeCalls.BacktraceCrashHandlerWrapper;
import backtraceio.library.services.BacktraceDatabaseContext;
import backtraceio.library.services.BacktraceDatabaseFileContext;
import java.io.File;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;
import p239k6.C6984b;

/* JADX INFO: loaded from: classes.dex */
public class BacktraceDatabase implements Database {

    /* JADX INFO: renamed from: l */
    public static boolean f4846l = false;

    /* JADX INFO: renamed from: m */
    public static Timer f4847m;

    /* JADX INFO: renamed from: a */
    public final transient String f4848a;

    /* JADX INFO: renamed from: b */
    public Api f4849b;

    /* JADX INFO: renamed from: c */
    public Context f4850c;

    /* JADX INFO: renamed from: d */
    public DatabaseContext f4851d;

    /* JADX INFO: renamed from: e */
    public DatabaseFileContext f4852e;

    /* JADX INFO: renamed from: f */
    public BacktraceDatabaseSettings f4853f;

    /* JADX INFO: renamed from: g */
    public boolean f4854g;

    /* JADX INFO: renamed from: h */
    public Breadcrumbs f4855h;

    /* JADX INFO: renamed from: i */
    public CrashHandlerConfiguration f4856i;

    /* JADX INFO: renamed from: j */
    public boolean f4857j;

    /* JADX INFO: renamed from: k */
    public NativeCommunication f4858k;

    /* JADX INFO: renamed from: backtraceio.library.BacktraceDatabase$a */
    public class C1147a extends TimerTask {

        /* JADX INFO: renamed from: backtraceio.library.BacktraceDatabase$a$a */
        public class a implements OnServerResponseEventListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BacktraceDatabaseRecord f4860a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CountDownLatch f4861b;

            public a(BacktraceDatabaseRecord backtraceDatabaseRecord, CountDownLatch countDownLatch) {
                this.f4860a = backtraceDatabaseRecord;
                this.f4861b = countDownLatch;
            }

            @Override // backtraceio.library.events.OnServerResponseEventListener
            public void onEvent(BacktraceResult backtraceResult) {
                if (backtraceResult.status == BacktraceResultStatus.Ok) {
                    BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - deleting record");
                    BacktraceDatabase.this.delete(this.f4860a);
                } else {
                    BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - closing record");
                    this.f4860a.close();
                }
                this.f4861b.countDown();
            }
        }

        public C1147a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String string = Calendar.getInstance().getTime().toString();
            BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - " + string);
            if (BacktraceDatabase.this.f4851d == null) {
                BacktraceLogger.m6446w(BacktraceDatabase.this.f4848a, "Timer - database context is null: " + string);
                return;
            }
            if (BacktraceDatabase.this.f4851d.isEmpty()) {
                BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - database is empty (no records): " + string);
                return;
            }
            if (BacktraceDatabase.f4846l) {
                BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - another timer works now: " + string);
                return;
            }
            BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - continue working: " + string);
            boolean unused = BacktraceDatabase.f4846l = true;
            BacktraceDatabase.f4847m.cancel();
            BacktraceDatabase.f4847m.purge();
            Timer unused2 = BacktraceDatabase.f4847m = null;
            BacktraceDatabaseRecord backtraceDatabaseRecordFirst = BacktraceDatabase.this.f4851d.first();
            while (backtraceDatabaseRecordFirst != null) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                BacktraceData backtraceData = backtraceDatabaseRecordFirst.getBacktraceData();
                if (backtraceData != null && backtraceData.getReport() != null) {
                    BacktraceDatabase.this.f4849b.send(backtraceData, new a(backtraceDatabaseRecordFirst, countDownLatch));
                    try {
                        countDownLatch.await();
                    } catch (Exception e10) {
                        BacktraceLogger.m6445e(BacktraceDatabase.this.f4848a, "Error during waiting for result in Timer", e10);
                    }
                    if (backtraceDatabaseRecordFirst.valid() && !backtraceDatabaseRecordFirst.locked) {
                        BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - record is valid and unlocked");
                        break;
                    }
                } else {
                    BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Timer - backtrace data or report is null - deleting record");
                    BacktraceDatabase.this.delete(backtraceDatabaseRecordFirst);
                }
                backtraceDatabaseRecordFirst = BacktraceDatabase.this.f4851d.first();
            }
            BacktraceLogger.m6443d(BacktraceDatabase.this.f4848a, "Setup new timer");
            boolean unused3 = BacktraceDatabase.f4846l = false;
            BacktraceDatabase.this.m6436n();
        }
    }

    public BacktraceDatabase() {
        String simpleName = BacktraceDatabase.class.getSimpleName();
        this.f4848a = simpleName;
        this.f4854g = false;
        this.f4857j = false;
        this.f4858k = new BacktraceCrashHandlerWrapper();
        BacktraceLogger.m6446w(simpleName, "Disabled instance of BacktraceDatabase created, native crashes won't be captured");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6423a(BacktraceDatabase backtraceDatabase, long j10) {
        backtraceDatabase.getClass();
        backtraceDatabase.addAttribute("breadcrumbs.lastId", Long.toString(j10));
    }

    private native void disable();

    @Override // backtraceio.library.interfaces.Database
    public BacktraceDatabaseRecord add(BacktraceReport backtraceReport, Map<String, Object> map) {
        return add(backtraceReport, map, false);
    }

    public native void addAttribute(String str, String str2);

    @Override // backtraceio.library.interfaces.Database
    public Boolean addNativeAttribute(String str, Object obj) {
        if (!this.f4857j) {
            return Boolean.FALSE;
        }
        if (str == null || obj == null) {
            return Boolean.FALSE;
        }
        if (!TypeHelper.isPrimitiveOrPrimitiveWrapperOrString(obj.getClass())) {
            return Boolean.FALSE;
        }
        addAttribute(str, obj.toString());
        return Boolean.TRUE;
    }

    @Override // backtraceio.library.interfaces.Database
    public void clear() {
        DatabaseContext databaseContext = this.f4851d;
        if (databaseContext != null) {
            databaseContext.clear();
        }
        DatabaseFileContext databaseFileContext = this.f4852e;
        if (databaseFileContext != null) {
            databaseFileContext.clear();
        }
    }

    @Override // backtraceio.library.interfaces.Database
    public void delete(BacktraceDatabaseRecord backtraceDatabaseRecord) {
        DatabaseContext databaseContext = this.f4851d;
        if (databaseContext == null || backtraceDatabaseRecord == null) {
            return;
        }
        databaseContext.delete(backtraceDatabaseRecord);
    }

    @Override // backtraceio.library.interfaces.Database
    public void disableNativeIntegration() {
        disable();
        this.f4857j = false;
    }

    @Override // backtraceio.library.interfaces.Database
    public void flush() {
        if (this.f4849b == null) {
            throw new IllegalArgumentException("BacktraceApi is required if you want to use Flush method");
        }
        BacktraceDatabaseRecord backtraceDatabaseRecordFirst = this.f4851d.first();
        while (backtraceDatabaseRecordFirst != null) {
            BacktraceData backtraceData = backtraceDatabaseRecordFirst.getBacktraceData();
            delete(backtraceDatabaseRecordFirst);
            if (backtraceData != null) {
                this.f4849b.send(backtraceData, null);
            }
            backtraceDatabaseRecordFirst = this.f4851d.first();
        }
    }

    @Override // backtraceio.library.interfaces.Database
    public Iterable<BacktraceDatabaseRecord> get() {
        DatabaseContext databaseContext = this.f4851d;
        if (databaseContext == null) {
            return null;
        }
        return databaseContext.get();
    }

    @Override // backtraceio.library.interfaces.Database
    public Breadcrumbs getBreadcrumbs() {
        return this.f4855h;
    }

    @Override // backtraceio.library.interfaces.Database
    public long getDatabaseSize() {
        return this.f4851d.getDatabaseSize();
    }

    @Override // backtraceio.library.interfaces.Database
    public BacktraceDatabaseSettings getSettings() {
        return this.f4853f;
    }

    /* JADX INFO: renamed from: j */
    public final String m6432j() {
        return this.f4853f.getDatabasePath();
    }

    /* JADX INFO: renamed from: k */
    public final void m6433k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m6434l();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        BacktraceLogger.m6443d(this.f4848a, "Loading " + this.f4851d.count() + " reports took " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " milliseconds");
    }

    /* JADX INFO: renamed from: l */
    public final void m6434l() {
        Iterator<File> it = this.f4852e.getRecords().iterator();
        while (it.hasNext()) {
            BacktraceDatabaseRecord fromFile = BacktraceDatabaseRecord.readFromFile(it.next());
            if (fromFile != null) {
                if (fromFile.valid()) {
                    this.f4851d.add(fromFile);
                    m6437o();
                    fromFile.close();
                } else {
                    fromFile.delete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6435m() {
        this.f4852e.removeOrphaned(this.f4851d.get());
    }

    /* JADX INFO: renamed from: n */
    public final void m6436n() {
        Timer timer = new Timer();
        f4847m = timer;
        timer.scheduleAtFixedRate(new C1147a(), this.f4853f.getRetryInterval() * 1000, this.f4853f.getRetryInterval() * 1000);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m6437o() {
        if (this.f4851d.count() + 1 > this.f4853f.getMaxRecordCount() && this.f4853f.getMaxRecordCount() != 0 && !this.f4851d.removeOldestRecord()) {
            BacktraceLogger.m6444e(this.f4848a, "Can't remove last record. Database size is invalid");
            return false;
        }
        if (this.f4853f.getMaxDatabaseSize() == 0 || this.f4851d.getDatabaseSize() <= this.f4853f.getMaxDatabaseSize()) {
            return true;
        }
        int i10 = 5;
        while (this.f4851d.getDatabaseSize() > this.f4853f.getMaxDatabaseSize()) {
            this.f4851d.removeOldestRecord();
            i10--;
            if (i10 == 0) {
                break;
            }
        }
        return i10 != 0;
    }

    @Override // backtraceio.library.interfaces.Database
    public void setApi(Api api) {
        this.f4849b = api;
    }

    @Override // backtraceio.library.interfaces.Database
    public Boolean setupNativeIntegration(BacktraceBase backtraceBase, C6984b c6984b) {
        return setupNativeIntegration(backtraceBase, c6984b, false);
    }

    @Override // backtraceio.library.interfaces.Database
    public void start() {
        if (this.f4853f == null) {
            return;
        }
        DatabaseContext databaseContext = this.f4851d;
        if (databaseContext != null && !databaseContext.isEmpty()) {
            this.f4854g = true;
            return;
        }
        m6433k();
        m6435m();
        if (this.f4853f.getRetryBehavior() == RetryBehavior.ByInterval || this.f4853f.isAutoSendMode()) {
            m6436n();
        }
        this.f4854g = true;
    }

    @Override // backtraceio.library.interfaces.Database
    public boolean validConsistency() {
        return this.f4852e.validFileConsistency();
    }

    @Override // backtraceio.library.interfaces.Database
    public BacktraceDatabaseRecord add(BacktraceReport backtraceReport, Map<String, Object> map, boolean z10) {
        if (!this.f4854g || backtraceReport == null || !m6437o()) {
            return null;
        }
        return this.f4851d.add(backtraceReport.toBacktraceData(this.f4850c, map, z10));
    }

    @Override // backtraceio.library.interfaces.Database
    public Boolean setupNativeIntegration(BacktraceBase backtraceBase, C6984b c6984b, boolean z10) {
        return setupNativeIntegration(backtraceBase, c6984b, z10, UnwindingMode.REMOTE_DUMPWITHOUTCRASH);
    }

    @Override // backtraceio.library.interfaces.Database
    public Boolean setupNativeIntegration(BacktraceBase backtraceBase, C6984b c6984b, boolean z10, UnwindingMode unwindingMode) {
        if (this.f4854g && getSettings() != null) {
            if (!this.f4856i.isSupportedAbi().booleanValue()) {
                return Boolean.FALSE;
            }
            long currentTimeMillis = DebugHelper.getCurrentTimeMillis();
            String string = c6984b.m29405c().toString();
            if (string == null) {
                return Boolean.FALSE;
            }
            String strUseCrashpadDirectory = this.f4856i.useCrashpadDirectory(getSettings().getDatabasePath());
            BacktraceAttributes backtraceAttributes = new BacktraceAttributes(this.f4850c, backtraceBase.attributes);
            backtraceAttributes.attributes.put(BacktraceAttributeConsts.ErrorType, BacktraceAttributeConsts.CrashAttributeType);
            String[] strArr = (String[]) backtraceAttributes.attributes.keySet().toArray(new String[0]);
            String[] strArr2 = (String[]) backtraceAttributes.attributes.values().toArray(new String[0]);
            int size = backtraceBase.attachments.size();
            String[] strArr3 = new String[size + 1];
            if (backtraceBase.attachments != null) {
                for (int i10 = 0; i10 < backtraceBase.attachments.size(); i10++) {
                    strArr3[i10] = backtraceBase.attachments.get(i10);
                }
            }
            strArr3[size] = this.f4855h.getBreadcrumbLogPath();
            boolean zInitializeJavaCrashHandler = this.f4858k.initializeJavaCrashHandler(string, strUseCrashpadDirectory, this.f4856i.getClassPath(), strArr, strArr2, strArr3, (String[]) this.f4856i.getCrashHandlerEnvironmentVariables(this.f4850c.getApplicationInfo()).toArray(new String[0]));
            this.f4857j = zInitializeJavaCrashHandler;
            if (zInitializeJavaCrashHandler && this.f4855h.isEnabled()) {
                this.f4855h.setOnSuccessfulBreadcrumbAddEventListener(new OnSuccessfulBreadcrumbAddEventListener() { // from class: k6.c
                    @Override // backtraceio.library.events.OnSuccessfulBreadcrumbAddEventListener
                    public final void onSuccessfulAdd(long j10) {
                        BacktraceDatabase.m6423a(this.f27613a, j10);
                    }
                });
            }
            long currentTimeMillis2 = DebugHelper.getCurrentTimeMillis();
            BacktraceLogger.m6443d(this.f4848a, "Setup native integration took " + (currentTimeMillis2 - currentTimeMillis) + " milliseconds");
            return Boolean.valueOf(this.f4857j);
        }
        return Boolean.FALSE;
    }

    public BacktraceDatabase(Context context, BacktraceDatabaseSettings backtraceDatabaseSettings) {
        this.f4848a = BacktraceDatabase.class.getSimpleName();
        this.f4854g = false;
        this.f4857j = false;
        this.f4858k = new BacktraceCrashHandlerWrapper();
        if (backtraceDatabaseSettings != null && context != null) {
            if (backtraceDatabaseSettings.getDatabasePath() != null && !backtraceDatabaseSettings.getDatabasePath().isEmpty()) {
                if (!FileHelper.isFileExists(backtraceDatabaseSettings.getDatabasePath()) && (!new File(backtraceDatabaseSettings.getDatabasePath()).mkdirs() || !FileHelper.isFileExists(backtraceDatabaseSettings.getDatabasePath()))) {
                    throw new IllegalArgumentException("Incorrect database path or application doesn't have permission to write to this path");
                }
                this.f4850c = context;
                this.f4853f = backtraceDatabaseSettings;
                this.f4851d = new BacktraceDatabaseContext(backtraceDatabaseSettings);
                this.f4852e = new BacktraceDatabaseFileContext(m6432j(), this.f4853f.getMaxDatabaseSize(), this.f4853f.getMaxRecordCount());
                this.f4855h = new BacktraceBreadcrumbs(m6432j());
                this.f4856i = new CrashHandlerConfiguration();
                return;
            }
            throw new IllegalArgumentException("Database path is null or empty");
        }
        throw new IllegalArgumentException("Database settings or application context is null");
    }
}
