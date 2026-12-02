package p099e9;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: e9.b */
/* JADX INFO: loaded from: classes.dex */
public class C4101b {

    /* JADX INFO: renamed from: a */
    public int f17107a = 1;

    @NonNull
    /* JADX INFO: renamed from: a */
    public C4101b m20466a(Object obj) {
        this.f17107a = (this.f17107a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    /* JADX INFO: renamed from: b */
    public int m20467b() {
        return this.f17107a;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final C4101b m20468c(boolean z10) {
        this.f17107a = (this.f17107a * 31) + (z10 ? 1 : 0);
        return this;
    }
}
