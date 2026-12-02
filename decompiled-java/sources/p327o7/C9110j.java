package p327o7;

import p151g7.C5731h0;
import p151g7.C5732i;
import p151g7.EnumC5733i0;
import p191i7.C6439l;
import p191i7.InterfaceC6430c;
import p360p7.AbstractC9967b;
import p454t7.C11196e;

/* JADX INFO: renamed from: o7.j */
/* JADX INFO: loaded from: classes3.dex */
public class C9110j implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34737a;

    /* JADX INFO: renamed from: b */
    public final a f34738b;

    /* JADX INFO: renamed from: c */
    public final boolean f34739c;

    /* JADX INFO: renamed from: o7.j$a */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* JADX INFO: renamed from: b */
        public static a m37327b(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public C9110j(String str, a aVar, boolean z10) {
        this.f34737a = str;
        this.f34738b = aVar;
        this.f34739c = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        if (c5731h0.m25825h0(EnumC5733i0.MergePathsApi19)) {
            return new C6439l(this);
        }
        C11196e.m44056c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public a m37323b() {
        return this.f34738b;
    }

    /* JADX INFO: renamed from: c */
    public String m37324c() {
        return this.f34737a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m37325d() {
        return this.f34739c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f34738b + '}';
    }
}
