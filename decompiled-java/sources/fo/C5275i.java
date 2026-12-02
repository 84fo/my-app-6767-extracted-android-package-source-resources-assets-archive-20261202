package fo;

import java.util.Objects;
import p111eo.C4383y;

/* JADX INFO: renamed from: fo.i */
/* JADX INFO: loaded from: classes3.dex */
public class C5275i {

    /* JADX INFO: renamed from: a */
    public final CharSequence f20844a;

    /* JADX INFO: renamed from: b */
    public final C4383y f20845b;

    public C5275i(CharSequence charSequence, C4383y c4383y) {
        Objects.requireNonNull(charSequence, "content must not be null");
        this.f20844a = charSequence;
        this.f20845b = c4383y;
    }

    /* JADX INFO: renamed from: c */
    public static C5275i m24411c(CharSequence charSequence, C4383y c4383y) {
        return new C5275i(charSequence, c4383y);
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m24412a() {
        return this.f20844a;
    }

    /* JADX INFO: renamed from: b */
    public C4383y m24413b() {
        return this.f20845b;
    }

    /* JADX INFO: renamed from: d */
    public C5275i m24414d(int i10, int i11) {
        int i12;
        CharSequence charSequenceSubSequence = this.f20844a.subSequence(i10, i11);
        C4383y c4383y = this.f20845b;
        return m24411c(charSequenceSubSequence, (c4383y == null || (i12 = i11 - i10) == 0) ? null : C4383y.m21364e(this.f20845b.m21368d(), c4383y.m21365a() + i10, this.f20845b.m21366b() + i10, i12));
    }
}
