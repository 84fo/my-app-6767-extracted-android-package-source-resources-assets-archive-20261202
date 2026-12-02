package p105ei;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.p017os.PowerManager$OnThermalStatusChangedListener;
import androidx.annotation.NonNull;
import com.roblox.engine.jni.NativeGLInterface;
import p340ok.C9721q;

/* JADX INFO: renamed from: ei.a1 */
/* JADX INFO: loaded from: classes2.dex */
public class C4279a1 {

    /* JADX INFO: renamed from: a */
    public final Context f17631a;

    /* JADX INFO: renamed from: b */
    public PowerManager$OnThermalStatusChangedListener f17632b;

    /* JADX INFO: renamed from: ei.a1$a */
    public class a implements PowerManager$OnThermalStatusChangedListener {
        public a() {
        }

        public void onThermalStatusChanged(int i10) {
            NativeGLInterface.reportThermalStateChanged(i10);
            C9721q.m38942b("ThermalStatusObserver", "onThermalStatusChanged: " + i10);
        }
    }

    public C4279a1(@NonNull Context context) {
        this.f17631a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m21056a() {
        PowerManager powerManager;
        if (Build.VERSION.SDK_INT < 29 || (powerManager = (PowerManager) this.f17631a.getSystemService("power")) == null) {
            return;
        }
        PowerManager$OnThermalStatusChangedListener powerManager$OnThermalStatusChangedListener = this.f17632b;
        if (powerManager$OnThermalStatusChangedListener != null) {
            powerManager.removeThermalStatusListener(powerManager$OnThermalStatusChangedListener);
        }
        NativeGLInterface.reportThermalStateChanged(powerManager.getCurrentThermalStatus());
        C9721q.m38948h("ThermalStatusObserver", "startObserving");
        a aVar = new a();
        this.f17632b = aVar;
        powerManager.addThermalStatusListener(aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m21057b() {
        PowerManager$OnThermalStatusChangedListener powerManager$OnThermalStatusChangedListener;
        if (Build.VERSION.SDK_INT < 29 || this.f17632b == null) {
            return;
        }
        C9721q.m38948h("ThermalStatusObserver", "stopObserving");
        PowerManager powerManager = (PowerManager) this.f17631a.getSystemService("power");
        if (powerManager == null || (powerManager$OnThermalStatusChangedListener = this.f17632b) == null) {
            return;
        }
        powerManager.removeThermalStatusListener(powerManager$OnThermalStatusChangedListener);
        this.f17632b = null;
        NativeGLInterface.reportThermalStateChanged(-1);
    }
}
