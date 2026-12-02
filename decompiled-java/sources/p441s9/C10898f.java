package p441s9;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p268l9.InterfaceC7489j;
import p329o9.C9177s;

/* JADX INFO: renamed from: s9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10898f {

    /* JADX INFO: renamed from: a */
    public final List f40380a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10893a f40381b;

    /* JADX INFO: renamed from: c */
    public final Executor f40382c;

    /* JADX INFO: renamed from: s9.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final List f40383a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public InterfaceC10893a f40384b;

        /* JADX INFO: renamed from: c */
        public Executor f40385c;

        @NonNull
        /* JADX INFO: renamed from: a */
        public a m43056a(@NonNull InterfaceC7489j interfaceC7489j) {
            this.f40383a.add(interfaceC7489j);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public C10898f m43057b() {
            return new C10898f(this.f40383a, this.f40384b, this.f40385c, true, null);
        }
    }

    public /* synthetic */ C10898f(List list, InterfaceC10893a interfaceC10893a, Executor executor, boolean z10, C10903k c10903k) {
        C9177s.m37508m(list, "APIs must not be null.");
        C9177s.m37497b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            C9177s.m37508m(interfaceC10893a, "Listener must not be null when listener executor is set.");
        }
        this.f40380a = list;
        this.f40381b = interfaceC10893a;
        this.f40382c = executor;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static a m43052d() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7489j> m43053a() {
        return this.f40380a;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC10893a m43054b() {
        return this.f40381b;
    }

    /* JADX INFO: renamed from: c */
    public Executor m43055c() {
        return this.f40382c;
    }
}
