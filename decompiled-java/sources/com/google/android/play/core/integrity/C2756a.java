package com.google.android.play.core.integrity;

import p502vd.C12071p;
import p502vd.C12074q;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C2756a extends IntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a */
    public String f10842a;

    /* JADX INFO: renamed from: b */
    public Long f10843b;

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest build() {
        String str = this.f10842a;
        if (str == null) {
            throw new IllegalStateException("Missing required properties: nonce");
        }
        C12071p c12071p = null;
        return new C12074q(str, this.f10843b, c12071p, c12071p);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setCloudProjectNumber(long j10) {
        this.f10843b = Long.valueOf(j10);
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setNonce(String str) {
        if (str == null) {
            throw new NullPointerException("Null nonce");
        }
        this.f10842a = str;
        return this;
    }
}
