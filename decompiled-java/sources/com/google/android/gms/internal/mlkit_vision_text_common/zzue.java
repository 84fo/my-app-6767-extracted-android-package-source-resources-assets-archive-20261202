package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p329o9.C9168p;
import p329o9.C9189w;
import p329o9.C9192x;
import p329o9.C9198z;
import p329o9.InterfaceC9195y;
import p457tb.InterfaceC11282f;

/* JADX INFO: loaded from: classes.dex */
public final class zzue {
    private final InterfaceC9195y zza;
    private final AtomicLong zzb = new AtomicLong(-1);

    public zzue(Context context, String str) {
        this.zza = C9192x.m37537b(context, C9198z.m37545a().m37548b("mlkit:vision").m37547a());
    }

    public static zzue zza(Context context) {
        return new zzue(context, "mlkit:vision");
    }

    public final /* synthetic */ void zzb(long j10, Exception exc) {
        this.zzb.set(j10);
    }

    public final synchronized void zzc(int i10, int i11, long j10, long j11) {
        AtomicLong atomicLong = this.zzb;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.zzb.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.zza.mo37543g(new C9189w(0, Arrays.asList(new C9168p(i10, i11, 0, j10, j11, null, null, 0, -1)))).mo12261e(new InterfaceC11282f() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.zzud
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                this.zza.zzb(jElapsedRealtime, exc);
            }
        });
    }
}
