package p268l9;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.Set;
import p242k9.C7042d;
import p268l9.C7480a.d;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9132d;
import p329o9.C9138f;
import p329o9.C9177s;
import p329o9.InterfaceC9156l;

/* JADX INFO: renamed from: l9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7480a<O extends d> {

    /* JADX INFO: renamed from: a */
    public final a f28680a;

    /* JADX INFO: renamed from: b */
    public final g f28681b;

    /* JADX INFO: renamed from: c */
    public final String f28682c;

    /* JADX INFO: renamed from: l9.a$a */
    public static abstract class a<T extends f, O> extends e<T, O> {
        @NonNull
        @Deprecated
        /* JADX INFO: renamed from: a */
        public T mo23878a(@NonNull Context context, @NonNull Looper looper, @NonNull C9138f c9138f, @NonNull O o10, @NonNull AbstractC7487h.a aVar, @NonNull AbstractC7487h.b bVar) {
            return (T) mo6421b(context, looper, c9138f, o10, aVar, bVar);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public T mo6421b(@NonNull Context context, @NonNull Looper looper, @NonNull C9138f c9138f, @NonNull O o10, @NonNull InterfaceC7918e interfaceC7918e, @NonNull InterfaceC7945n interfaceC7945n) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: renamed from: l9.a$b */
    public interface b {
    }

    /* JADX INFO: renamed from: l9.a$c */
    public static class c<C extends b> {
    }

    /* JADX INFO: renamed from: l9.a$d */
    public interface d {

        /* JADX INFO: renamed from: Oo */
        @NonNull
        public static final c f28683Oo = new c(null);

        /* JADX INFO: renamed from: l9.a$d$a */
        public interface a extends d {
            @NonNull
            /* JADX INFO: renamed from: K2 */
            Account m31185K2();
        }

        /* JADX INFO: renamed from: l9.a$d$b */
        public interface b extends d {
            /* JADX INFO: renamed from: z2 */
            GoogleSignInAccount m31186z2();
        }

        /* JADX INFO: renamed from: l9.a$d$c */
        public static final class c implements d {
            public c() {
            }

            public /* synthetic */ c(C7498s c7498s) {
            }
        }
    }

    /* JADX INFO: renamed from: l9.a$e */
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: renamed from: l9.a$f */
    public interface f extends b {
        @NonNull
        /* JADX INFO: renamed from: c */
        Set<Scope> mo26741c();

        void connect(@NonNull AbstractC9132d.c cVar);

        void disconnect();

        void disconnect(@NonNull String str);

        @NonNull
        C7042d[] getAvailableFeatures();

        @NonNull
        String getEndpointPackageName();

        String getLastDisconnectMessage();

        int getMinApkVersion();

        void getRemoteService(InterfaceC9156l interfaceC9156l, Set<Scope> set);

        boolean isConnected();

        boolean isConnecting();

        void onUserSignOut(@NonNull AbstractC9132d.e eVar);

        boolean requiresGooglePlayServices();

        boolean requiresSignIn();
    }

    /* JADX INFO: renamed from: l9.a$g */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> C7480a(@NonNull String str, @NonNull a<C, O> aVar, @NonNull g<C> gVar) {
        C9177s.m37508m(aVar, "Cannot construct an Api with a null ClientBuilder");
        C9177s.m37508m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f28682c = str;
        this.f28680a = aVar;
        this.f28681b = gVar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final a m31182a() {
        return this.f28680a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final c m31183b() {
        return this.f28681b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final String m31184c() {
        return this.f28682c;
    }
}
