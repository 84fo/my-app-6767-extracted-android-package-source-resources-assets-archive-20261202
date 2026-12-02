package p268l9;

import androidx.annotation.NonNull;
import p242k9.C7042d;

/* JADX INFO: renamed from: l9.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7497r extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a */
    public final C7042d f28719a;

    public C7497r(@NonNull C7042d c7042d) {
        this.f28719a = c7042d;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f28719a));
    }
}
