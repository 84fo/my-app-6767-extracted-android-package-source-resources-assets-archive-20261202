package p502vd;

import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* JADX INFO: renamed from: vd.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C12080s extends IntegrityTokenResponse {

    /* JADX INFO: renamed from: a */
    public final String f44122a;

    /* JADX INFO: renamed from: b */
    public final AbstractC12079r1 f44123b;

    public C12080s(String str, AbstractC12079r1 abstractC12079r1) {
        this.f44122a = str;
        this.f44123b = abstractC12079r1;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final String token() {
        return this.f44122a;
    }
}
