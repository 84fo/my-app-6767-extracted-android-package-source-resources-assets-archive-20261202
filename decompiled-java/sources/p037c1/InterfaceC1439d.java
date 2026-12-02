package p037c1;

import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: renamed from: c1.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1439d {

    /* JADX INFO: renamed from: c1.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f5940a;

        /* JADX INFO: renamed from: b */
        public final int f5941b;

        /* JADX INFO: renamed from: c */
        public final long f5942c;

        public a(int i10, int i11, long j10) {
            this.f5940a = i10;
            this.f5941b = i11;
            this.f5942c = j10;
        }

        /* JADX INFO: renamed from: a */
        public int m7717a() {
            return this.f5940a;
        }
    }

    /* JADX INFO: renamed from: a */
    a mo7714a(SessionConfiguration sessionConfiguration);
}
