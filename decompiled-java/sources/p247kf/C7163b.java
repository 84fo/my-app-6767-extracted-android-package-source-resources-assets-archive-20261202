package p247kf;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C2289z3;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p173hf.C6184b;
import p173hf.C6187e;
import p271lf.C7540b;
import p329o9.C9177s;
import p560xf.C12839a;
import p560xf.InterfaceC12840b;
import p560xf.InterfaceC12842d;

/* JADX INFO: renamed from: kf.b */
/* JADX INFO: loaded from: classes2.dex */
public class C7163b implements InterfaceC7162a {

    /* JADX INFO: renamed from: c */
    public static volatile InterfaceC7162a f27993c;

    /* JADX INFO: renamed from: a */
    public final AppMeasurementSdk f27994a;

    /* JADX INFO: renamed from: b */
    public final Map f27995b;

    public C7163b(AppMeasurementSdk appMeasurementSdk) {
        C9177s.m37507l(appMeasurementSdk);
        this.f27994a = appMeasurementSdk;
        this.f27995b = new ConcurrentHashMap();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static InterfaceC7162a m29932c(@NonNull C6187e c6187e, @NonNull Context context, @NonNull InterfaceC12842d interfaceC12842d) {
        C9177s.m37507l(c6187e);
        C9177s.m37507l(context);
        C9177s.m37507l(interfaceC12842d);
        C9177s.m37507l(context.getApplicationContext());
        if (f27993c == null) {
            synchronized (C7163b.class) {
                try {
                    if (f27993c == null) {
                        Bundle bundle = new Bundle(1);
                        if (c6187e.m26829u()) {
                            interfaceC12842d.mo38708b(C6184b.class, new Executor() { // from class: kf.d
                                @Override // java.util.concurrent.Executor
                                public final /* synthetic */ void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new InterfaceC12840b() { // from class: kf.c
                                @Override // p560xf.InterfaceC12840b
                                /* JADX INFO: renamed from: a */
                                public final /* synthetic */ void mo15044a(C12839a c12839a) {
                                    C7163b.m29933d(c12839a);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", c6187e.m26828t());
                        }
                        f27993c = new C7163b(C2289z3.m11458r(context, bundle).m11488s());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f27993c;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m29933d(C12839a c12839a) {
        boolean z10 = ((C6184b) c12839a.m49158a()).f23569a;
        synchronized (C7163b.class) {
            ((C7163b) C9177s.m37507l(f27993c)).f27994a.zza(z10);
        }
    }

    @Override // p247kf.InterfaceC7162a
    /* JADX INFO: renamed from: a */
    public void mo29930a(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (C7540b.m31271a(str) && C7540b.m31272b(str2, bundle) && C7540b.m31274d(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f27994a.logEvent(str, str2, bundle);
        }
    }

    @Override // p247kf.InterfaceC7162a
    /* JADX INFO: renamed from: b */
    public void mo29931b(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        if (C7540b.m31271a(str) && C7540b.m31273c(str, str2)) {
            this.f27994a.setUserProperty(str, str2, obj);
        }
    }
}
