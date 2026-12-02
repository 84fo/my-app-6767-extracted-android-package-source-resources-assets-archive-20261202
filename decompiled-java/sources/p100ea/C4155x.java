package p100ea;

import android.text.TextUtils;
import java.util.ArrayList;
import p169ha.C6166r;
import p268l9.C7480a;
import p329o9.C9171q;

/* JADX INFO: renamed from: ea.x */
/* JADX INFO: loaded from: classes.dex */
public final class C4155x implements C7480a.d {

    /* JADX INFO: renamed from: e */
    public final int f17169e;

    /* JADX INFO: renamed from: g */
    public final ArrayList f17171g;

    /* JADX INFO: renamed from: n */
    public final String f17178n;

    /* JADX INFO: renamed from: o */
    public final C6166r f17179o;

    /* JADX INFO: renamed from: a */
    public final boolean f17165a = false;

    /* JADX INFO: renamed from: b */
    public final boolean f17166b = true;

    /* JADX INFO: renamed from: c */
    public final int f17167c = 17;

    /* JADX INFO: renamed from: d */
    public final boolean f17168d = false;

    /* JADX INFO: renamed from: f */
    public final String f17170f = null;

    /* JADX INFO: renamed from: h */
    public final boolean f17172h = false;

    /* JADX INFO: renamed from: i */
    public final boolean f17173i = false;

    /* JADX INFO: renamed from: j */
    public final boolean f17174j = false;

    /* JADX INFO: renamed from: k */
    public final String f17175k = null;

    /* JADX INFO: renamed from: l */
    public final int f17176l = 0;

    /* JADX INFO: renamed from: m */
    public final int f17177m = 9;

    /* JADX INFO: renamed from: p */
    public final boolean f17180p = false;

    public /* synthetic */ C4155x(boolean z10, boolean z11, int i10, boolean z12, int i11, String str, ArrayList arrayList, boolean z13, boolean z14, boolean z15, String str2, int i12, int i13, String str3, C6166r c6166r, boolean z16, byte[] bArr) {
        this.f17169e = i11;
        this.f17171g = arrayList;
        this.f17178n = str3;
        this.f17179o = c6166r;
    }

    /* JADX INFO: renamed from: a */
    public static C4154w m20539a() {
        return new C4154w(null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4155x) {
            C4155x c4155x = (C4155x) obj;
            if (this.f17169e == c4155x.f17169e && this.f17171g.equals(c4155x.f17171g) && TextUtils.equals(null, null) && C9171q.m37480b(this.f17178n, c4155x.f17178n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.f17169e + 486741695) * 961) + this.f17171g.hashCode();
        String str = this.f17178n;
        return ((((iHashCode * 887503681) + 9) * 31) + (str == null ? 0 : str.hashCode())) * 31;
    }
}
