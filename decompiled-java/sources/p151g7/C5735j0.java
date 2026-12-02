package p151g7;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.HashSet;
import p454t7.C11196e;

/* JADX INFO: renamed from: g7.j0 */
/* JADX INFO: loaded from: classes3.dex */
public class C5735j0 {

    /* JADX INFO: renamed from: a */
    public final HashSet<EnumC5733i0> f22684a = new HashSet<>();

    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: a */
    public boolean m25878a(EnumC5733i0 enumC5733i0, boolean z10) {
        if (!z10) {
            return this.f22684a.remove(enumC5733i0);
        }
        if (Build.VERSION.SDK_INT >= enumC5733i0.f22680a) {
            return this.f22684a.add(enumC5733i0);
        }
        C11196e.m44056c(String.format("%s is not supported pre SDK %d", enumC5733i0.name(), Integer.valueOf(enumC5733i0.f22680a)));
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m25879b(EnumC5733i0 enumC5733i0) {
        return this.f22684a.contains(enumC5733i0);
    }
}
