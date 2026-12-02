package lt;

import androidx.annotation.NonNull;
import p111eo.AbstractC4377s;
import p111eo.InterfaceC4362d0;

/* JADX INFO: renamed from: lt.m */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7702m extends InterfaceC4362d0 {

    /* JADX INFO: renamed from: lt.m$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo31776a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull AbstractC4377s abstractC4377s);

        /* JADX INFO: renamed from: b */
        void mo31777b(@NonNull InterfaceC7702m interfaceC7702m, @NonNull AbstractC4377s abstractC4377s);
    }

    /* JADX INFO: renamed from: lt.m$b */
    public interface b {
        @NonNull
        /* JADX INFO: renamed from: a */
        InterfaceC7702m mo31818a(@NonNull C7696g c7696g, @NonNull InterfaceC7707r interfaceC7707r);

        @NonNull
        /* JADX INFO: renamed from: b */
        <N extends AbstractC4377s> b mo31819b(@NonNull Class<N> cls, c<? super N> cVar);
    }

    /* JADX INFO: renamed from: lt.m$c */
    public interface c<N extends AbstractC4377s> {
        /* JADX INFO: renamed from: a */
        void mo31820a(@NonNull InterfaceC7702m interfaceC7702m, @NonNull N n10);
    }

    /* JADX INFO: renamed from: E */
    void mo31808E(@NonNull AbstractC4377s abstractC4377s);

    @NonNull
    C7710u builder();

    /* JADX INFO: renamed from: c */
    void mo31809c(int i10, Object obj);

    /* JADX INFO: renamed from: d */
    boolean mo31810d(@NonNull AbstractC4377s abstractC4377s);

    /* JADX INFO: renamed from: i */
    <N extends AbstractC4377s> void mo31811i(@NonNull N n10, int i10);

    @NonNull
    /* JADX INFO: renamed from: k */
    InterfaceC7707r mo31812k();

    int length();

    /* JADX INFO: renamed from: n */
    void mo31813n(@NonNull AbstractC4377s abstractC4377s);

    /* JADX INFO: renamed from: s */
    void mo31814s(@NonNull AbstractC4377s abstractC4377s);

    @NonNull
    /* JADX INFO: renamed from: u */
    C7696g mo31815u();

    /* JADX INFO: renamed from: v */
    void mo31816v();

    /* JADX INFO: renamed from: y */
    void mo31817y();
}
