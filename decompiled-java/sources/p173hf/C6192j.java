package p173hf;

import androidx.annotation.NonNull;
import p329o9.C9177s;

/* JADX INFO: renamed from: hf.j */
/* JADX INFO: loaded from: classes2.dex */
public class C6192j extends Exception {
    @Deprecated
    public C6192j() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6192j(@NonNull String str) {
        super(str);
        C9177s.m37502g(str, "Detail message must not be empty");
    }
}
