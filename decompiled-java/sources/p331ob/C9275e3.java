package p331ob;

import android.text.TextUtils;

/* JADX INFO: renamed from: ob.e3 */
/* JADX INFO: loaded from: classes.dex */
public final class C9275e3 {

    /* JADX INFO: renamed from: a */
    public final EnumC9516s8 f35163a;

    public C9275e3(EnumC9516s8 enumC9516s8) {
        this.f35163a = enumC9516s8;
    }

    /* JADX INFO: renamed from: c */
    public static C9275e3 m37710c(String str) {
        return new C9275e3((TextUtils.isEmpty(str) || str.length() > 1) ? EnumC9516s8.UNINITIALIZED : C9564v8.m38224j(str.charAt(0)));
    }

    /* JADX INFO: renamed from: a */
    public final EnumC9516s8 m37711a() {
        return this.f35163a;
    }

    /* JADX INFO: renamed from: b */
    public final String m37712b() {
        return String.valueOf(C9564v8.m38225m(this.f35163a));
    }
}
