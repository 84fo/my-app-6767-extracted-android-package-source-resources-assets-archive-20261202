package gb;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import java.util.Objects;
import p268l9.AbstractC7486g;

/* JADX INFO: renamed from: gb.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5813i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5833n f22871a;

    public C5813i(InterfaceC5833n interfaceC5833n) {
        this.f22871a = interfaceC5833n;
    }

    /* JADX INFO: renamed from: a */
    public static C5813i m26016a(Application application) {
        return new C5813i(C5839p.m26049a(application));
    }

    /* JADX INFO: renamed from: b */
    public final Task m26017b(final InterfaceC5809h interfaceC5809h) {
        Objects.requireNonNull(interfaceC5809h);
        return this.f22871a.mo25989a(new InterfaceC5829m() { // from class: gb.g
            @Override // gb.InterfaceC5829m
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Task mo26003a(AbstractC7486g abstractC7486g) {
                return interfaceC5809h.mo26007a(abstractC7486g);
            }
        });
    }
}
