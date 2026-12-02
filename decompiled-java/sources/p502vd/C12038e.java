package p502vd;

import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* JADX INFO: renamed from: vd.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12038e implements IntegrityManager {

    /* JADX INFO: renamed from: a */
    public final C12062m f44046a;

    public C12038e(C12062m c12062m) {
        this.f44046a = c12062m;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task<IntegrityTokenResponse> requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        return this.f44046a.m46628b(integrityTokenRequest);
    }
}
