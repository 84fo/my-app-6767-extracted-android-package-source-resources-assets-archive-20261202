package p105ei;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.model.BatteryStatus;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p340ok.C9721q;

/* JADX INFO: renamed from: ei.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4294i {

    /* JADX INFO: renamed from: a */
    public final Context f17679a;

    /* JADX INFO: renamed from: b */
    public final BatteryManager f17680b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f17681c = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: ei.h
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return C4294i.m21099b(runnable);
        }
    });

    /* JADX INFO: renamed from: d */
    public ScheduledFuture<?> f17682d;

    public C4294i(@NonNull Context context) {
        this.f17679a = context;
        this.f17680b = (BatteryManager) context.getSystemService("batterymanager");
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Thread m21099b(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("BatteryStatusObserver-" + System.currentTimeMillis());
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: c */
    public static Boolean m21100c(Intent intent, String str) {
        if (intent == null || !intent.hasExtra(str)) {
            return null;
        }
        return Boolean.valueOf(intent.getBooleanExtra(str, false));
    }

    /* JADX INFO: renamed from: e */
    public static Integer m21101e(Intent intent, String str) {
        int intExtra;
        if (intent == null || !intent.hasExtra(str) || (intExtra = intent.getIntExtra(str, Integer.MIN_VALUE)) == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(intExtra);
    }

    /* JADX INFO: renamed from: g */
    public static BatteryStatus.EnumC3123b m21102g(Integer num) {
        if (num == null) {
            return BatteryStatus.EnumC3123b.UNKNOWN;
        }
        for (BatteryStatus.EnumC3123b enumC3123b : BatteryStatus.EnumC3123b.values()) {
            if (enumC3123b.f12679b == num.intValue()) {
                return enumC3123b;
            }
        }
        return BatteryStatus.EnumC3123b.UNKNOWN;
    }

    /* JADX INFO: renamed from: d */
    public final Integer m21103d(int i10) {
        BatteryManager batteryManager = this.f17680b;
        if (batteryManager == null) {
            return null;
        }
        long longProperty = batteryManager.getLongProperty(i10);
        if (longProperty != Long.MIN_VALUE) {
            return Integer.valueOf((int) longProperty);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final Long m21104f(int i10) {
        BatteryManager batteryManager = this.f17680b;
        if (batteryManager == null) {
            return null;
        }
        long longProperty = batteryManager.getLongProperty(i10);
        if (longProperty != Long.MIN_VALUE) {
            return Long.valueOf(longProperty);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m21105h() {
        Integer num;
        Intent intentRegisterReceiver = this.f17679a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return;
        }
        BatteryStatus batteryStatus = new BatteryStatus();
        batteryStatus.chargeCounter = m21103d(1);
        Integer numM21103d = m21103d(2);
        batteryStatus.currentNow = numM21103d;
        if (numM21103d != null && Math.abs(numM21103d.intValue()) < 42000) {
            batteryStatus.currentNow = Integer.valueOf(batteryStatus.currentNow.intValue() * 1000);
        }
        Integer numM21103d2 = m21103d(3);
        batteryStatus.currentAverage = numM21103d2;
        if (numM21103d2 != null && Math.abs(numM21103d2.intValue()) < 42000) {
            batteryStatus.currentAverage = Integer.valueOf(batteryStatus.currentAverage.intValue() * 1000);
        }
        batteryStatus.energyCounter = m21104f(5);
        BatteryStatus.EnumC3124c enumC3124cM16309b = BatteryStatus.EnumC3124c.m16309b(m21101e(intentRegisterReceiver, "status"));
        batteryStatus.status = Integer.valueOf(enumC3124cM16309b.f12686a);
        BatteryStatus.EnumC3123b enumC3123bM21102g = m21102g(m21101e(intentRegisterReceiver, "plugged"));
        batteryStatus.plugged = Integer.valueOf(enumC3123bM21102g.f12678a);
        if (enumC3123bM21102g == BatteryStatus.EnumC3123b.NOT_PLUGGED) {
            Integer num2 = batteryStatus.currentNow;
            if (num2 != null && num2.intValue() > 0) {
                batteryStatus.currentNow = Integer.valueOf(-batteryStatus.currentNow.intValue());
                Integer num3 = batteryStatus.currentAverage;
                if (num3 != null) {
                    batteryStatus.currentAverage = Integer.valueOf(-num3.intValue());
                }
            }
        } else if (enumC3123bM21102g != BatteryStatus.EnumC3123b.UNKNOWN && (num = batteryStatus.currentNow) != null && num.intValue() < 0) {
            batteryStatus.currentNow = Integer.valueOf(-batteryStatus.currentNow.intValue());
            Integer num4 = batteryStatus.currentAverage;
            if (num4 != null) {
                batteryStatus.currentAverage = Integer.valueOf(-num4.intValue());
            }
        }
        Integer numM21101e = m21101e(intentRegisterReceiver, "level");
        Integer numM21101e2 = m21101e(intentRegisterReceiver, "scale");
        if (numM21101e != null && numM21101e2 != null) {
            batteryStatus.batteryPercentage = Integer.valueOf((numM21101e.intValue() * 100) / numM21101e2.intValue());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            batteryStatus.batteryLow = m21100c(intentRegisterReceiver, "battery_low");
        }
        batteryStatus.voltage = m21101e(intentRegisterReceiver, "voltage");
        Integer numM21101e3 = m21101e(intentRegisterReceiver, "temperature");
        if (numM21101e3 != null) {
            batteryStatus.temperature = Float.valueOf(numM21101e3.intValue() / 10.0f);
        }
        batteryStatus.technology = intentRegisterReceiver.getStringExtra("technology");
        batteryStatus.health = Integer.valueOf(BatteryStatus.EnumC3122a.m16306b(m21101e(intentRegisterReceiver, "health")));
        batteryStatus.present = m21100c(intentRegisterReceiver, "present");
        Integer num5 = batteryStatus.currentNow;
        if (num5 != null && batteryStatus.voltage != null) {
            batteryStatus.power = Integer.valueOf((int) ((num5.intValue() / 1000.0f) * (batteryStatus.voltage.intValue() / 1000.0f)));
        }
        batteryStatus.batterySaverMode = Boolean.valueOf(((PowerManager) this.f17679a.getSystemService("power")).isPowerSaveMode());
        C9721q.m38948h("rbx.perfdata", "perfdata battery " + enumC3123bM21102g.name() + " " + enumC3124cM16309b.name() + " " + batteryStatus.currentNow + "uAmps " + batteryStatus.power + "mW");
        NativeGLInterface.reportBatteryStatus(batteryStatus);
    }

    /* JADX INFO: renamed from: i */
    public void m21106i() {
        m21107j();
        C9721q.m38948h("BatteryStatusObserver", "startObserving");
        this.f17682d = this.f17681c.scheduleWithFixedDelay(new Runnable() { // from class: ei.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f17676a.m21105h();
            }
        }, 0L, 15000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: j */
    public void m21107j() {
        ScheduledFuture<?> scheduledFuture = this.f17682d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f17682d = null;
        }
    }
}
