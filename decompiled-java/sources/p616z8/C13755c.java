package p616z8;

import android.os.Bundle;
import androidx.annotation.NonNull;
import p268l9.C7480a;
import p329o9.C9171q;

/* JADX INFO: renamed from: z8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13755c implements C7480a.d {

    /* JADX INFO: renamed from: b */
    @NonNull
    public static final C13755c f50166b = new C13755c(new Bundle(), null);

    /* JADX INFO: renamed from: a */
    public final Bundle f50167a;

    public /* synthetic */ C13755c(Bundle bundle, C13761i c13761i) {
        this.f50167a = bundle;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final Bundle m52288a() {
        return new Bundle(this.f50167a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13755c) {
            return C9171q.m37479a(this.f50167a, ((C13755c) obj).f50167a);
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f50167a);
    }
}
