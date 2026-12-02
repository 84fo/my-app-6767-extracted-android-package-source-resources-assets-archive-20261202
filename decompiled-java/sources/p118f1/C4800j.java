package p118f1;

import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: f1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C4800j extends C4842x.b {

    /* JADX INFO: renamed from: j */
    public final int f19206j;

    /* JADX INFO: renamed from: k */
    public final int f19207k;

    /* JADX INFO: renamed from: l */
    public final String f19208l;

    /* JADX INFO: renamed from: m */
    public final List<Size> f19209m;

    public C4800j(int i10, int i11, String str, List<Size> list) {
        this.f19206j = i10;
        this.f19207k = i11;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f19208l = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.f19209m = list;
    }

    @Override // p118f1.C4842x.b
    /* JADX INFO: renamed from: c */
    public int mo22722c() {
        return this.f19207k;
    }

    @Override // p118f1.C4842x.b
    /* JADX INFO: renamed from: d */
    public String mo22723d() {
        return this.f19208l;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4842x.b) {
            C4842x.b bVar = (C4842x.b) obj;
            if (this.f19206j == bVar.mo22725g() && this.f19207k == bVar.mo22722c() && this.f19208l.equals(bVar.mo22723d()) && this.f19209m.equals(bVar.mo22724f())) {
                return true;
            }
        }
        return false;
    }

    @Override // p118f1.C4842x.b
    /* JADX INFO: renamed from: f */
    public List<Size> mo22724f() {
        return this.f19209m;
    }

    @Override // p118f1.C4842x.b
    /* JADX INFO: renamed from: g */
    public int mo22725g() {
        return this.f19206j;
    }

    public int hashCode() {
        return ((((((this.f19206j ^ 1000003) * 1000003) ^ this.f19207k) * 1000003) ^ this.f19208l.hashCode()) * 1000003) ^ this.f19209m.hashCode();
    }

    public String toString() {
        return "ConstantQuality{value=" + this.f19206j + ", highSpeedValue=" + this.f19207k + ", name=" + this.f19208l + ", typicalSizes=" + this.f19209m + "}";
    }
}
