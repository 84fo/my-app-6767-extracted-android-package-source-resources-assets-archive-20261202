package p623zh;

import dj.C3862h;
import p105ei.C4288f;
import p105ei.SurfaceHolderCallbackC4277a;
import p121f4.ComponentCallbacksC4919q;
import p340ok.C9721q;
import p535wk.C12613b;
import p535wk.C12614c;
import p535wk.C12615d;

/* JADX INFO: renamed from: zh.a */
/* JADX INFO: loaded from: classes2.dex */
public class C13854a {

    /* JADX INFO: renamed from: a */
    public final String f50347a = "rbx.appshell";

    /* JADX INFO: renamed from: b */
    public InterfaceC13858e f50348b;

    /* JADX INFO: renamed from: c */
    public int f50349c;

    public C13854a(InterfaceC13858e interfaceC13858e, int i10) {
        this.f50348b = interfaceC13858e;
        this.f50349c = i10;
    }

    /* JADX INFO: renamed from: a */
    public C12614c m52441a(String str) {
        return new C12615d(str);
    }

    /* JADX INFO: renamed from: b */
    public C12613b m52442b(long j10) {
        return new C12613b("AppShellNotifications", Long.toString(j10), "StartConversationWithId", "Chat");
    }

    /* JADX INFO: renamed from: c */
    public C12613b m52443c(long j10) {
        return new C12613b("AppShellNotifications", Long.toString(j10), "StartConversationWithUserId", "Chat");
    }

    /* JADX INFO: renamed from: d */
    public SurfaceHolderCallbackC4277a m52444d() {
        ComponentCallbacksC4919q componentCallbacksC4919qMo15134r = this.f50348b.mo15134r(m52445e());
        if (componentCallbacksC4919qMo15134r instanceof SurfaceHolderCallbackC4277a) {
            return (SurfaceHolderCallbackC4277a) componentCallbacksC4919qMo15134r;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final String m52445e() {
        return C13854a.class.getName();
    }

    /* JADX INFO: renamed from: f */
    public boolean m52446f() {
        C4288f.m21062j().m21083r();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m52447g(C13856c c13856c) {
        SurfaceHolderCallbackC4277a surfaceHolderCallbackC4277aM52444d = m52444d();
        if (surfaceHolderCallbackC4277aM52444d == null) {
            C9721q.m38948h("rbx.appshell", "onShow: Create a GL fragment for LuaApp...");
            surfaceHolderCallbackC4277aM52444d = new SurfaceHolderCallbackC4277a();
        }
        C9721q.m38942b("rbx.appshell", "onShow: ... state = " + c13856c.getName() + ", IsLoggedIn = " + C3862h.m19727e().m19734f());
        if (C3862h.m19727e().m19734f()) {
            m52449i(c13856c);
        }
        this.f50348b.mo15136v(this.f50349c, surfaceHolderCallbackC4277aM52444d, m52445e());
    }

    /* JADX INFO: renamed from: h */
    public void m52448h(C12614c c12614c) {
        C4288f.m21062j().m21063A(c12614c);
    }

    /* JADX INFO: renamed from: i */
    public void m52449i(C13856c c13856c) {
        if (!c13856c.getName().equals("CHAT_TAG")) {
            if (c13856c.getName().equals("AVATAR_EDITOR_TAG")) {
                C9721q.m38948h("rbx.appshell", "sendAppEvents() start avatar");
                m52448h(m52441a("AvatarEditor"));
                return;
            } else if (c13856c.getName().equals("HOME_TAG")) {
                C9721q.m38948h("rbx.appshell", "sendAppEvents() start home");
                m52448h(m52441a("Home"));
                return;
            } else {
                if (c13856c.getName().equals("GAMES_TAG")) {
                    C9721q.m38948h("rbx.appshell", "sendAppEvents() start games");
                    m52448h(m52441a("Games"));
                    return;
                }
                return;
            }
        }
        C9721q.m38948h("rbx.appshell", "sendAppEvents() start chat");
        m52448h(m52441a("Chat"));
        long jM52453f = c13856c.m52453f("USER_ID_EXTRA", -1L);
        long jM52453f2 = c13856c.m52453f("CHAT_CONVERSATION_ID", -1L);
        if (jM52453f != -1) {
            C9721q.m38948h("rbx.appshell", "sendAppEvents() userId:" + jM52453f);
            m52450j(m52443c(jM52453f));
            return;
        }
        if (jM52453f2 != -1) {
            C9721q.m38948h("rbx.appshell", "sendAppEvents() conversationId:" + jM52453f2);
            m52450j(m52442b(jM52453f2));
        }
    }

    /* JADX INFO: renamed from: j */
    public void m52450j(C12613b c12613b) {
        C4288f.m21062j().m21065C(c12613b);
    }
}
