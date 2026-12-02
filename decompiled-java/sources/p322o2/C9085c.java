package p322o2;

import androidx.annotation.NonNull;
import p554x8.AbstractC12808a;

/* JADX INFO: renamed from: o2.c */
/* JADX INFO: loaded from: classes.dex */
public class C9085c extends AbstractC12808a<C9085c> {

    /* JADX INFO: renamed from: e */
    public C9083a[] f34578e;

    public C9085c() {
        super("Shortcut");
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public C9085c m37132l(@NonNull C9083a... c9083aArr) {
        this.f34578e = c9083aArr;
        return m49077c("capability", c9083aArr);
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public C9085c m37133m(@NonNull String str) {
        m49078d(str);
        return m49076b("shortcutDescription", str);
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C9085c m37134n(@NonNull String str) {
        m49081g(str);
        return m49076b("shortcutLabel", str);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public C9085c m37135o(@NonNull String str) {
        return m49076b("shortcutUrl", str);
    }
}
