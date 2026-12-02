package p268l9;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p291m9.C7963t;
import p329o9.C9177s;

/* JADX INFO: renamed from: l9.l */
/* JADX INFO: loaded from: classes.dex */
public final class C7491l {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static <R extends InterfaceC7495p> AbstractC7490k<R> m31231a(@NonNull R r10, @NonNull AbstractC7487h abstractC7487h) {
        C9177s.m37508m(r10, "Result must not be null");
        C9177s.m37497b(!r10.mo9750n().m9749F3(), "Status code must not be SUCCESS");
        C7500u c7500u = new C7500u(abstractC7487h, r10);
        c7500u.m9758h(r10);
        return c7500u;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static AbstractC7490k<Status> m31232b(@NonNull Status status, @NonNull AbstractC7487h abstractC7487h) {
        C9177s.m37508m(status, "Result must not be null");
        C7963t c7963t = new C7963t(abstractC7487h);
        c7963t.m9758h(status);
        return c7963t;
    }
}
