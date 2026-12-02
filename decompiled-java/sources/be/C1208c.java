package be;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: renamed from: be.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1208c extends AbstractC1226u {

    /* JADX INFO: renamed from: a */
    public final File f5033a;

    /* JADX INFO: renamed from: b */
    public final String f5034b;

    public C1208c(File file, String str) {
        if (file == null) {
            throw new NullPointerException("Null splitFile");
        }
        this.f5033a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.f5034b = str;
    }

    @Override // be.AbstractC1226u
    @NonNull
    /* JADX INFO: renamed from: a */
    public final File mo6628a() {
        return this.f5033a;
    }

    @Override // be.AbstractC1226u
    @NonNull
    /* JADX INFO: renamed from: b */
    public final String mo6629b() {
        return this.f5034b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1226u) {
            AbstractC1226u abstractC1226u = (AbstractC1226u) obj;
            if (this.f5033a.equals(abstractC1226u.mo6628a()) && this.f5034b.equals(abstractC1226u.mo6629b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5033a.hashCode() ^ 1000003) * 1000003) ^ this.f5034b.hashCode();
    }

    public final String toString() {
        return "SplitFileInfo{splitFile=" + this.f5033a.toString() + ", splitId=" + this.f5034b + "}";
    }
}
