package bh;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import bi.C1336h;
import bn.AbstractC1357k;
import bn.C1358l;
import cl.C1666a;
import cl.InterfaceC1671f;
import com.roblox.client.ActivityNativeMain;
import com.roblox.client.game.C2973c;
import com.roblox.client.implementation.AppImplementations;
import com.roblox.client.startup.MainGameActivity;
import dj.C3858d;
import dk.C3863a;
import fk.InterfaceC5230a;
import fk.InterfaceC5231b;
import fk.InterfaceC5232c;
import fk.InterfaceC5233d;
import fk.InterfaceC5234e;
import fk.InterfaceC5235f;
import fk.InterfaceC5236g;
import fk.InterfaceC5237h;
import fk.InterfaceC5238i;
import fk.InterfaceC5239j;
import fk.InterfaceC5240k;
import mv.AbstractC8403i0;
import p078di.C3845d;
import p105ei.C4304n;
import p198ih.InterfaceC6515a;
import p198ih.InterfaceC6516b;
import p199ij.InterfaceC6518a;
import p250kl.C7181d;
import p339oj.C9699a;
import p340ok.C9721q;
import p387qh.InterfaceC10276a;
import p422rj.InterfaceC10759s;
import p445sw.InterfaceC11137d;
import p537wm.C12626f;
import pm.C10080r;
import si.InterfaceC10995a;

/* JADX INFO: renamed from: bh.z */
/* JADX INFO: loaded from: classes2.dex */
public class C1326z {

    /* JADX INFO: renamed from: a */
    public final String f5676a;

    /* JADX INFO: renamed from: b */
    public Object f5677b;

    /* JADX INFO: renamed from: bh.z$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C2973c f5678a = new C2973c();
    }

    /* JADX INFO: renamed from: bh.z$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C1326z f5679a = new C1326z();
    }

    /* JADX INFO: renamed from: h */
    public static C1326z m6945h() {
        return b.f5679a;
    }

    /* JADX INFO: renamed from: a */
    public C4304n m6946a(C4304n.a aVar, C4304n.b bVar) {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5231b) {
            return ((InterfaceC5231b) obj).m24289a(aVar, bVar);
        }
        C9721q.m38949i("rbx.main", "Using default DataModelNotifications");
        return new C4304n(aVar, bVar);
    }

    /* JADX INFO: renamed from: b */
    public C3845d m6947b() {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5233d) {
            return ((InterfaceC5233d) obj).m24291a();
        }
        C9721q.m38942b("rbx.main", "Using default GenericWebFragment");
        return new C3845d();
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC6515a m6948c(Context context) {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC6516b) {
            return ((InterfaceC6516b) obj).getRtcAudioManager(context);
        }
        C9721q.m38942b("rbx.main", "No AudioRtcManager");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public C3858d m6949d() {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5230a) {
            return ((InterfaceC5230a) obj).getAppsFlyerManager();
        }
        C9721q.m38942b("rbx.main", "No AppsFlyer");
        return new C3858d();
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C10080r m6950e() {
        Object obj = this.f5677b;
        return obj instanceof InterfaceC10276a ? ((InterfaceC10276a) obj).m41177a() : C10080r.m40190y();
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C2973c m6951f() {
        Object obj = this.f5677b;
        return obj instanceof InterfaceC5232c ? ((InterfaceC5232c) obj).m24290a() : a.f5678a;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C12626f m6952g() {
        Object obj = this.f5677b;
        return obj instanceof InterfaceC10995a ? ((InterfaceC10995a) obj).getIdentityProtocol() : C12626f.m48268z();
    }

    /* JADX INFO: renamed from: i */
    public Intent m6953i(Context context) {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5234e) {
            return ((InterfaceC5234e) obj).m24292a(context);
        }
        if (C1336h.m7066a().mo7174P1() && C1336h.m7066a().mo7078B3()) {
            return new Intent(context, (Class<?>) MainGameActivity.class);
        }
        C9721q.m38949i("rbx.main", "Using default Main class");
        return new Intent(context, (Class<?>) ActivityNativeMain.class);
    }

    /* JADX INFO: renamed from: j */
    public C9699a m6954j(Activity activity) {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5235f) {
            return ((InterfaceC5235f) obj).m24293a(activity);
        }
        C9721q.m38942b("rbx.main", "Using empty Midas");
        return new C9699a();
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public AbstractC1357k m6955k() {
        Object obj = this.f5677b;
        return obj instanceof InterfaceC6518a ? ((InterfaceC6518a) obj).getPermissionsProtocol() : C1358l.m7530U();
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC1671f m6956l() {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5237h) {
            return ((InterfaceC5237h) obj).m24295a();
        }
        C9721q.m38949i("rbx.main", "Using default Provider");
        return new C1666a();
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC10759s m6957m() {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5238i) {
            return ((InterfaceC5238i) obj).m24296a();
        }
        C9721q.m38942b("rbx.main", "No default push registrar");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC11137d<AbstractC8403i0> m6958n(C7181d c7181d) {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5236g) {
            return ((InterfaceC5236g) obj).m24294a(c7181d);
        }
        C9721q.m38942b("rbx.main", "No default push registration call");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public Intent m6959o(Context context) {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5239j) {
            return ((InterfaceC5239j) obj).m24297a(context);
        }
        throw new RuntimeException("No StartActivityIntentFactory interface implemented");
    }

    /* JADX INFO: renamed from: p */
    public C3863a m6960p() {
        Object obj = this.f5677b;
        if (obj instanceof InterfaceC5240k) {
            return ((InterfaceC5240k) obj).m24298a();
        }
        C9721q.m38942b("rbx.main", "Using empty TSS");
        return new C3863a();
    }

    public C1326z() {
        this.f5676a = "com.roblox.client.implementation.AppImplementations";
        try {
            this.f5677b = AppImplementations.class.newInstance();
        } catch (ClassNotFoundException unused) {
            C9721q.m38951k("rbx.main", "Failed to find implementation class");
        } catch (IllegalAccessException | InstantiationException unused2) {
            C9721q.m38951k("rbx.main", "Failed to instantiate implementation");
        }
    }
}
