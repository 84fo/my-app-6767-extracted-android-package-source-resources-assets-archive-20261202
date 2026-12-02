package p591yf;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: yf.j */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC13253j {

    /* JADX INFO: renamed from: yf.j$a */
    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* JADX INFO: renamed from: a */
        public final int f48535a;

        a(int i10) {
            this.f48535a = i10;
        }

        /* JADX INFO: renamed from: b */
        public int m50670b() {
            return this.f48535a;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    a mo50666b(@NonNull String str);
}
