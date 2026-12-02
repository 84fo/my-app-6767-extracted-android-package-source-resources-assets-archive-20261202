package p026b6;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import p150g6.C5670j0;
import p583y5.AbstractC13134w;
import p583y5.C13096d;
import p583y5.EnumC13090a;
import p583y5.EnumC13136x;
import p583y5.InterfaceC13092b;

/* JADX INFO: renamed from: b6.d */
/* JADX INFO: loaded from: classes.dex */
public class C1119d {

    /* JADX INFO: renamed from: d */
    public static final String f4638d = AbstractC13134w.m50185i("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a */
    public final ComponentName f4639a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13092b f4640b;

    /* JADX INFO: renamed from: c */
    public final boolean f4641c;

    /* JADX INFO: renamed from: b6.d$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4642a;

        static {
            int[] iArr = new int[EnumC13136x.values().length];
            f4642a = iArr;
            try {
                iArr[EnumC13136x.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4642a[EnumC13136x.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4642a[EnumC13136x.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4642a[EnumC13136x.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4642a[EnumC13136x.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C1119d(Context context, InterfaceC13092b interfaceC13092b, boolean z10) {
        this.f4640b = interfaceC13092b;
        this.f4639a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f4641c = z10;
    }

    /* JADX INFO: renamed from: b */
    public static JobInfo.TriggerContentUri m6314b(C13096d.c cVar) {
        return new JobInfo.TriggerContentUri(cVar.getUri(), cVar.getIsTriggeredForDescendants() ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public static int m6315c(EnumC13136x enumC13136x) {
        int i10 = a.f4642a[enumC13136x.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        AbstractC13134w.m50183e().mo50186a(f4638d, "API version too low. Cannot convert network type value " + enumC13136x);
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public static void m6316d(JobInfo.Builder builder, EnumC13136x enumC13136x) {
        if (Build.VERSION.SDK_INT < 30 || enumC13136x != EnumC13136x.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m6315c(enumC13136x));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* JADX INFO: renamed from: a */
    public JobInfo m6317a(C5670j0 c5670j0, int i10) {
        String traceTag;
        C13096d c13096d = c5670j0.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c5670j0.id);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c5670j0.getGeneration());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c5670j0.m25582o());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.f4639a).setRequiresCharging(c13096d.getRequiresCharging()).setRequiresDeviceIdle(c13096d.getRequiresDeviceIdle()).setExtras(persistableBundle);
        NetworkRequest networkRequestM50079d = c13096d.m50079d();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 28 || networkRequestM50079d == null) {
            m6316d(extras, c13096d.getRequiredNetworkType());
        } else {
            C1120e.m6318a(extras, networkRequestM50079d);
        }
        if (!c13096d.getRequiresDeviceIdle()) {
            extras.setBackoffCriteria(c5670j0.backoffDelayDuration, c5670j0.backoffPolicy == EnumC13090a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(c5670j0.m25571c() - this.f4640b.mo50065a(), 0L);
        if (i11 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c5670j0.expedited && this.f4641c) {
            extras.setImportantWhileForeground(true);
        }
        if (c13096d.m50082g()) {
            Iterator<C13096d.c> it = c13096d.m50078c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m6314b(it.next()));
            }
            extras.setTriggerContentUpdateDelay(c13096d.getContentTriggerUpdateDelayMillis());
            extras.setTriggerContentMaxDelay(c13096d.getContentTriggerMaxDelayMillis());
        }
        extras.setPersisted(false);
        int i12 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(c13096d.getRequiresBatteryNotLow());
        extras.setRequiresStorageNotLow(c13096d.getRequiresStorageNotLow());
        boolean z10 = c5670j0.runAttemptCount > 0;
        boolean z11 = jMax > 0;
        if (i12 >= 31 && c5670j0.expedited && !z10 && !z11) {
            extras.setExpedited(true);
        }
        if (i12 >= 35 && (traceTag = c5670j0.getTraceTag()) != null) {
            extras.setTraceTag(traceTag);
        }
        return extras.build();
    }
}
