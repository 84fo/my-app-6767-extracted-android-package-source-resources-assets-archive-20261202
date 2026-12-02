package p422rj;

import android.content.Context;
import java.util.HashMap;
import p340ok.C9721q;
import p480uj.InterfaceC11728j0;

/* JADX INFO: renamed from: rj.u */
/* JADX INFO: loaded from: classes2.dex */
public class C10761u {

    /* JADX INFO: renamed from: a */
    public HashMap<String, InterfaceC10750j> f39817a;

    /* JADX INFO: renamed from: b */
    public HashMap<Long, String> f39818b;

    /* JADX INFO: renamed from: rj.u$a */
    public class a implements InterfaceC10750j {

        /* JADX INFO: renamed from: a */
        public String f39819a;

        public a(String str) {
            this.f39819a = str;
        }

        @Override // p422rj.InterfaceC10750j
        /* JADX INFO: renamed from: a */
        public void mo42225a(Context context, String str) {
            C9721q.m38945e("rbx.push", "PNS expireById() unknown type: " + this.f39819a);
        }

        @Override // p422rj.InterfaceC10750j
        /* JADX INFO: renamed from: c */
        public void mo42226c(Context context, InterfaceC11728j0 interfaceC11728j0) {
            C9721q.m38945e("rbx.push", "PNS put() unknown type: " + this.f39819a);
        }

        @Override // p422rj.InterfaceC10750j
        public void clear() {
            C9721q.m38945e("rbx.push", "PNS clear() unknown type: " + this.f39819a);
        }

        @Override // p422rj.InterfaceC10750j
        /* JADX INFO: renamed from: d */
        public void mo42227d(Context context, long j10) {
            C9721q.m38945e("rbx.push", "PNS expireToDate() unknown type: " + this.f39819a);
        }
    }

    /* JADX INFO: renamed from: rj.u$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C10761u f39821a = new C10761u();
    }

    /* JADX INFO: renamed from: c */
    public static C10761u m42345c() {
        return b.f39821a;
    }

    /* JADX INFO: renamed from: a */
    public void m42346a() {
        this.f39818b.clear();
        this.f39817a.clear();
        m42351g();
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC10750j m42347b(String str) {
        return this.f39817a.get(str);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC10750j m42348d(String str) {
        if (!this.f39817a.containsKey(str)) {
            this.f39817a.put(str, new a(str));
        }
        return this.f39817a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC10750j m42349e(String str, long j10) {
        if (!this.f39817a.containsKey(str)) {
            this.f39817a.put(str, new C10743c(j10));
        }
        return this.f39817a.get(str);
    }

    /* JADX INFO: renamed from: f */
    public String m42350f(long j10) {
        return this.f39818b.get(Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: g */
    public void m42351g() {
        this.f39817a.put("FriendRequestReceived", new C10747g());
        this.f39817a.put("FriendRequestAccepted", new C10746f());
        this.f39817a.put("PrivateMessageReceived", new C10752l());
    }

    /* JADX INFO: renamed from: h */
    public String m42352h(long j10, String str) {
        return this.f39818b.put(Long.valueOf(j10), str);
    }

    /* JADX INFO: renamed from: i */
    public void m42353i(String str) {
        this.f39817a.remove(str);
    }

    public C10761u() {
        this.f39817a = new HashMap<>();
        this.f39818b = new HashMap<>();
        m42351g();
    }
}
