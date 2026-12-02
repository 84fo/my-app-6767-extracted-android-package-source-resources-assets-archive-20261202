package p329o9;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import p242k9.C7046f;
import p268l9.C7480a;

/* JADX INFO: renamed from: o9.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9157l0 {

    /* JADX INFO: renamed from: a */
    public final SparseIntArray f34897a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    public C7046f f34898b;

    public C9157l0(@NonNull C7046f c7046f) {
        C9177s.m37507l(c7046f);
        this.f34898b = c7046f;
    }

    /* JADX INFO: renamed from: a */
    public final int m37468a(Context context, int i10) {
        return this.f34897a.get(i10, -1);
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: b */
    public final int m37469b(@NonNull Context context, @NonNull C7480a.f fVar) {
        C9177s.m37507l(context);
        C9177s.m37507l(fVar);
        int iMo29541h = 0;
        if (!fVar.requiresGooglePlayServices()) {
            return 0;
        }
        int minApkVersion = fVar.getMinApkVersion();
        int iM37468a = m37468a(context, minApkVersion);
        if (iM37468a != -1) {
            return iM37468a;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.f34897a.size()) {
                iMo29541h = -1;
                break;
            }
            int iKeyAt = this.f34897a.keyAt(i10);
            if (iKeyAt > minApkVersion && this.f34897a.get(iKeyAt) == 0) {
                break;
            }
            i10++;
        }
        if (iMo29541h == -1) {
            iMo29541h = this.f34898b.mo29541h(context, minApkVersion);
        }
        this.f34897a.put(minApkVersion, iMo29541h);
        return iMo29541h;
    }

    /* JADX INFO: renamed from: c */
    public final void m37470c() {
        this.f34897a.clear();
    }
}
