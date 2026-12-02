package p156go;

import bo.C1378l;
import java.util.Objects;
import p111eo.AbstractC4377s;

/* JADX INFO: renamed from: go.g */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC5972g {
    /* JADX INFO: renamed from: a */
    static InterfaceC5972g m26253a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC5972g m26254b(AbstractC4377s abstractC4377s, C5973h c5973h) {
        Objects.requireNonNull(abstractC4377s, "node must not be null");
        Objects.requireNonNull(c5973h, "position must not be null");
        return new C1378l(abstractC4377s, c5973h);
    }
}
