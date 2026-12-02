package org.webrtc.voiceengine;

import java.util.Set;
import p204j.ActivityC6690b;

/* JADX INFO: renamed from: org.webrtc.voiceengine.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9793a {

    /* JADX INFO: renamed from: a */
    public static AbstractC9793a f36889a;

    /* JADX INFO: renamed from: org.webrtc.voiceengine.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo39184a(String str, Set<String> set);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC9793a m39189b() {
        return f36889a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m39190c() {
        return f36889a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m39191a() {
        AbstractC9793a abstractC9793a = f36889a;
        if (this == abstractC9793a) {
            abstractC9793a.mo39192d();
            f36889a = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo39192d();

    /* JADX INFO: renamed from: e */
    public abstract void mo39193e(ActivityC6690b activityC6690b);

    /* JADX INFO: renamed from: f */
    public void m39194f(boolean z10) {
    }

    /* JADX INFO: renamed from: g */
    public void m39195g(AbstractC9793a abstractC9793a) {
        f36889a = abstractC9793a;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo39196h(a aVar);

    /* JADX INFO: renamed from: i */
    public abstract void mo39197i();
}
