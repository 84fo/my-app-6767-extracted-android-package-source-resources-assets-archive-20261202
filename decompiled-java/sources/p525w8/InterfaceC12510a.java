package p525w8;

import android.os.Bundle;
import androidx.annotation.NonNull;
import p329o9.C9177s;
import p527wa.C12532f0;

/* JADX INFO: renamed from: w8.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC12510a {

    /* JADX INFO: renamed from: w8.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Bundle f45847a = new Bundle();

        /* JADX INFO: renamed from: b */
        public final String f45848b;

        /* JADX INFO: renamed from: c */
        public String f45849c;

        /* JADX INFO: renamed from: d */
        public String f45850d;

        /* JADX INFO: renamed from: e */
        public String f45851e;

        /* JADX INFO: renamed from: f */
        public String f45852f;

        public a(@NonNull String str) {
            this.f45848b = str;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public InterfaceC12510a m48076a() {
            C9177s.m37508m(this.f45849c, "setObject is required before calling build().");
            C9177s.m37508m(this.f45850d, "setObject is required before calling build().");
            return new C12532f0(this.f45848b, this.f45849c, this.f45850d, this.f45851e, this.f45852f, this.f45847a);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m48077b(@NonNull String str, @NonNull String str2) {
            C9177s.m37507l(str);
            C9177s.m37507l(str2);
            this.f45849c = str;
            this.f45850d = str2;
            return this;
        }
    }
}
