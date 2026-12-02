package p274lj;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.widget.Toast;
import bh.C1250b1;
import bh.C1303r0;
import bh.C1311u;
import com.roblox.client.provider.ShellConfigurationContentProvider;
import p200ik.C6560k0;
import p248kj.C7172b;
import p340ok.C9721q;
import p532wh.C12589c;
import ph.C10050c;
import ph.EnumC10048a;

/* JADX INFO: renamed from: lj.d */
/* JADX INFO: loaded from: classes2.dex */
public class C7589d implements InterfaceC7594i {

    /* JADX INFO: renamed from: a */
    public final String f29000a = "rbx.config";

    /* JADX INFO: renamed from: b */
    public Context f29001b;

    /* JADX INFO: renamed from: c */
    public ShellConfigurationContentProvider f29002c;

    public C7589d(ShellConfigurationContentProvider shellConfigurationContentProvider, Context context) {
        this.f29002c = shellConfigurationContentProvider;
        this.f29001b = context;
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: a */
    public Cursor mo31476a(Uri uri) {
        return new C7172b(this.f29002c.m15709d());
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: b */
    public EnumC10048a mo31477b(InterfaceC7594i.a aVar) {
        if (aVar == InterfaceC7594i.a.GET) {
            return EnumC10048a.GetConfig;
        }
        if (aVar == InterfaceC7594i.a.POST) {
            return EnumC10048a.PostConfig;
        }
        return null;
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: c */
    public void mo31473c(Uri uri, ContentValues contentValues) {
        if (contentValues.containsKey("settings_param")) {
            String asString = contentValues.getAsString("settings_param");
            C9721q.m38942b("rbx.config", "new payload:" + asString);
            m31478f().m40128l(asString);
            m31479g().mo29944b(asString);
        }
        if (contentValues.containsKey("channel_param")) {
            String asString2 = contentValues.getAsString("channel_param");
            C9721q.m38942b("rbx.config", "new robloxChannel:" + asString2);
            m31478f().m40134r(asString2);
            m31479g().mo29949g(asString2);
        }
        if (contentValues.containsKey("base_url_param")) {
            String asString3 = contentValues.getAsString("base_url_param");
            C9721q.m38942b("rbx.config", "new baseUrl:" + asString3);
            m31478f().m40129m(asString3);
            m31479g().mo29945c(asString3);
        }
        if (contentValues.containsKey("user_agent_param")) {
            String asString4 = contentValues.getAsString("user_agent_param");
            C9721q.m38942b("rbx.config", "set user agent:" + asString4);
            m31478f().m40135s(asString4);
            m31479g().mo29947e(asString4);
        }
        if (contentValues.containsKey("dev_branch") || contentValues.containsKey("dev_commit")) {
            String asString5 = contentValues.getAsString("dev_branch");
            C9721q.m38948h("rbx.config", "set dev branch: " + asString5);
            m31478f().m40131o(asString5);
            m31479g().mo29946d(asString5);
            String asString6 = contentValues.getAsString("dev_commit");
            C9721q.m38948h("rbx.config", "set dev commit: " + asString6);
            m31478f().m40132p(asString6);
            m31479g().mo29943a(asString6);
            C12589c.m48191d(this.f29001b, asString5, asString6);
            new Handler(this.f29001b.getMainLooper()).post(new Runnable() { // from class: lj.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28998a.m31480h();
                }
            });
        }
        if (contentValues.containsKey("dev_rpc_ip_port_override")) {
            String asString7 = contentValues.getAsString("dev_rpc_ip_port_override");
            C9721q.m38942b("rbx.config", "set dev rpc ip and port:" + asString7);
            m31478f().m40133q(asString7);
            m31479g().mo29948f(asString7);
            C1311u.m6886e(this.f29001b, asString7);
            new Handler(this.f29001b.getMainLooper()).post(new Runnable() { // from class: lj.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28999a.m31481i();
                }
            });
            if (C6560k0.m27911s(this.f29001b).m27937v()) {
                C1250b1.m6752Q0(true);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final C10050c m31478f() {
        return this.f29002c.m15709d();
    }

    /* JADX INFO: renamed from: g */
    public final C10050c.a m31479g() {
        return this.f29002c.m15708c();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m31480h() {
        Toast.makeText(this.f29001b.getApplicationContext(), C1303r0.f5419R, 0).show();
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m31481i() {
        Toast.makeText(this.f29001b.getApplicationContext(), C1303r0.f5419R, 0).show();
    }
}
