package backtraceio.library.models.database;

import android.content.Context;
import backtraceio.library.common.BacktraceSerializeHelper;
import backtraceio.library.common.BacktraceStringHelper;
import backtraceio.library.common.FileHelper;
import backtraceio.library.interfaces.DatabaseRecordWriter;
import backtraceio.library.logger.BacktraceLogger;
import backtraceio.library.models.BacktraceData;
import backtraceio.library.models.json.BacktraceReport;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import mg.InterfaceC8061c;

/* JADX INFO: loaded from: classes.dex */
public class BacktraceDatabaseRecord {
    private static final transient String LOG_TAG = "BacktraceDatabaseRecord";

    @InterfaceC8061c("DataPath")
    private String diagnosticDataPath;

    /* JADX INFO: renamed from: id */
    @InterfaceC8061c("Id")
    public UUID f4868id;
    public transient boolean locked;
    private final transient String path;
    private transient BacktraceData record;

    @InterfaceC8061c("RecordName")
    private String recordPath;
    private final transient DatabaseRecordWriter recordWriter;

    @InterfaceC8061c("ReportPath")
    private String reportPath;

    @InterfaceC8061c("Size")
    private long size;

    public BacktraceDatabaseRecord(BacktraceData backtraceData, String str) {
        this.locked = false;
        this.f4868id = UUID.fromString(backtraceData.getUuid());
        this.record = backtraceData;
        this.path = str;
        this.recordWriter = new BacktraceDatabaseRecordWriter(str);
    }

    public static BacktraceDatabaseRecord readFromFile(File file) {
        String str = LOG_TAG;
        BacktraceLogger.m6443d(str, "Reading JSON from passed file");
        String file2 = FileHelper.readFile(file);
        if (!BacktraceStringHelper.isNullOrEmpty(file2)) {
            return (BacktraceDatabaseRecord) BacktraceSerializeHelper.fromJson(file2, BacktraceDatabaseRecord.class);
        }
        BacktraceLogger.m6446w(str, "JSON from passed file is null or empty");
        return null;
    }

    public boolean close() {
        String str = LOG_TAG;
        BacktraceLogger.m6443d(str, "Trying unlock database record");
        try {
            this.locked = false;
            this.record = null;
            BacktraceLogger.m6443d(str, "Record unlocked");
            return true;
        } catch (Exception unused) {
            BacktraceLogger.m6444e(LOG_TAG, "Can not unlock record");
            return false;
        }
    }

    public void delete() {
        BacktraceLogger.m6443d(LOG_TAG, "Trying delete files from database");
        delete(this.reportPath);
        delete(this.diagnosticDataPath);
        delete(this.recordPath);
    }

    @Deprecated
    public BacktraceData getBacktraceData(Context context) {
        return getBacktraceData();
    }

    public String getDiagnosticDataPath() {
        return this.diagnosticDataPath;
    }

    public String getRecordPath() {
        return this.recordPath;
    }

    public String getReportPath() {
        return this.reportPath;
    }

    public long getSize() {
        return this.size;
    }

    public boolean save() {
        try {
            String str = LOG_TAG;
            BacktraceLogger.m6443d(str, "Trying saving data to internal app storage");
            this.diagnosticDataPath = save(this.record, String.format("%s-attachment", this.f4868id));
            this.reportPath = save(this.record.getReport(), String.format("%s-report", this.f4868id));
            this.recordPath = new File(this.path, String.format("%s-record.json", this.f4868id)).getAbsolutePath();
            this.size += (long) BacktraceSerializeHelper.toJson(this).getBytes(StandardCharsets.UTF_8).length;
            this.recordWriter.write(this, String.format("%s-record", this.f4868id));
            BacktraceLogger.m6443d(str, "Saving data to internal app storage successful");
            return true;
        } catch (Exception e10) {
            BacktraceLogger.m6445e(LOG_TAG, "Received IOException while saving data to database", e10);
            return false;
        }
    }

    public boolean valid() {
        return FileHelper.isFileExists(this.diagnosticDataPath) && FileHelper.isFileExists(this.reportPath);
    }

    public BacktraceData getBacktraceData() {
        BacktraceData backtraceData = this.record;
        if (backtraceData != null) {
            return backtraceData;
        }
        if (!valid()) {
            BacktraceLogger.m6446w(LOG_TAG, "Database record is invalid");
            return null;
        }
        String file = FileHelper.readFile(new File(this.diagnosticDataPath));
        String file2 = FileHelper.readFile(new File(this.reportPath));
        try {
            BacktraceLogger.m6443d(LOG_TAG, "Deserialization diagnostic data");
            BacktraceData backtraceData2 = (BacktraceData) BacktraceSerializeHelper.fromJson(file, BacktraceData.class);
            backtraceData2.report = (BacktraceReport) BacktraceSerializeHelper.fromJson(file2, BacktraceReport.class);
            return backtraceData2;
        } catch (Exception e10) {
            BacktraceLogger.m6445e(LOG_TAG, "Exception occurs on deserialization of diagnostic data", e10);
            return null;
        }
    }

    private void delete(String str) {
        try {
            if (FileHelper.isFileExists(str)) {
                BacktraceLogger.m6443d(LOG_TAG, "Passed path exist, trying delete file on database record");
                new File(str).delete();
            }
        } catch (Exception e10) {
            BacktraceLogger.m6445e(LOG_TAG, String.format("Cannot delete file: %s", str), e10);
        }
    }

    public BacktraceDatabaseRecord(String str, String str2, String str3, String str4, String str5, long j10) {
        this.locked = false;
        this.f4868id = UUID.fromString(str);
        this.recordPath = str3;
        this.diagnosticDataPath = str4;
        this.reportPath = str5;
        this.path = str2;
        this.size = j10;
        this.recordWriter = new BacktraceDatabaseRecordWriter(str2);
        this.record = getBacktraceData();
    }

    private String save(Object obj, String str) {
        try {
            if (obj == null) {
                BacktraceLogger.m6446w(LOG_TAG, "Passed data parameter is null");
                return BuildConfig.FLAVOR;
            }
            byte[] bytes = BacktraceSerializeHelper.toJson(obj).getBytes(StandardCharsets.UTF_8);
            this.size += (long) bytes.length;
            return this.recordWriter.write(bytes, str);
        } catch (Exception e10) {
            BacktraceLogger.m6445e(LOG_TAG, "Received IOException while saving data to database", e10);
            return BuildConfig.FLAVOR;
        }
    }
}
