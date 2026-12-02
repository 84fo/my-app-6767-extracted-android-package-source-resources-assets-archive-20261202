package p454t7;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import p151g7.C5724e;
import p151g7.InterfaceC5741m0;

/* JADX INFO: renamed from: t7.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11195d implements InterfaceC5741m0 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f41480a = new HashSet();

    @Override // p151g7.InterfaceC5741m0
    /* JADX INFO: renamed from: a */
    public void mo25887a(String str) {
        mo25890d(str, null);
    }

    @Override // p151g7.InterfaceC5741m0
    /* JADX INFO: renamed from: b */
    public void mo25888b(String str, Throwable th2) {
        if (C5724e.f22587a) {
            Log.d("LOTTIE", str, th2);
        }
    }

    @Override // p151g7.InterfaceC5741m0
    /* JADX INFO: renamed from: c */
    public void mo25889c(String str) {
        m44053e(str, null);
    }

    @Override // p151g7.InterfaceC5741m0
    /* JADX INFO: renamed from: d */
    public void mo25890d(String str, Throwable th2) {
        Set<String> set = f41480a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th2);
        set.add(str);
    }

    /* JADX INFO: renamed from: e */
    public void m44053e(String str, Throwable th2) {
        if (C5724e.f22587a) {
            Log.d("LOTTIE", str, th2);
        }
    }
}
