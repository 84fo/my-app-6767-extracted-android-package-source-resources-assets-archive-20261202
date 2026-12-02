package bg;

import androidx.annotation.NonNull;
import p173hf.C6192j;

/* JADX INFO: renamed from: bg.i */
/* JADX INFO: loaded from: classes2.dex */
public class C1236i extends C6192j {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final a f5090a;

    /* JADX INFO: renamed from: bg.i$a */
    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public C1236i(@NonNull a aVar) {
        this.f5090a = aVar;
    }

    public C1236i(@NonNull String str, @NonNull a aVar) {
        super(str);
        this.f5090a = aVar;
    }
}
