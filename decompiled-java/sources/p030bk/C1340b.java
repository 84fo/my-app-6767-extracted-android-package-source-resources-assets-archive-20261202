package p030bk;

import bh.C1312u0;
import dj.C3861g;

/* JADX INFO: renamed from: bk.b */
/* JADX INFO: loaded from: classes2.dex */
public class C1340b {
    /* JADX INFO: renamed from: a */
    public void m7458a() {
        C3861g.m19667b().m19717q("Android-AppRouter-RouteHandledByLua");
    }

    /* JADX INFO: renamed from: b */
    public void m7459b() {
        C3861g.m19667b().m19717q("Android-AppRouter-RouteHandledNatively");
    }

    /* JADX INFO: renamed from: c */
    public void m7460c(String str, String str2) {
        C3861g.m19667b().m19717q("Android-AppRouter-ErrorIncorrectParamName");
        C1312u0.m6893f("appRouter", "incorrectParamName", "Event:" + str + ". URL:" + str2);
    }

    /* JADX INFO: renamed from: d */
    public void m7461d(String str, String str2) {
        C3861g.m19667b().m19717q("Android-AppRouter-ErrorIncorrectParamValue");
        C1312u0.m6893f("appRouter", "incorrectParamValue", "Event:" + str + ". URL:" + str2);
    }

    /* JADX INFO: renamed from: e */
    public void m7462e(String str) {
        C3861g.m19667b().m19717q("Android-AppRouter-ErrorInvalidJson");
        C1312u0.m6893f("appRouter", "invalidJson", str);
    }

    /* JADX INFO: renamed from: f */
    public void m7463f(String str, String str2) {
        C3861g.m19667b().m19717q("Android-AppRouter-ErrorNoParamsFoundForEvent");
        C1312u0.m6893f("appRouter", "noParamsFoundForEvent", "Event:" + str + ". URL:" + str2);
    }

    /* JADX INFO: renamed from: g */
    public void m7464g(String str) {
        C3861g.m19667b().m19717q("Android-AppRouter-ErrorNoRoutesParsed");
        C1312u0.m6893f("appRouter", "noRoutesParsed", str);
    }

    /* JADX INFO: renamed from: h */
    public void m7465h() {
        C3861g.m19667b().m19717q("Android-AppRouter-ParseRouteCalled");
    }

    /* JADX INFO: renamed from: i */
    public void m7466i() {
        C3861g.m19667b().m19717q("Android-AppRouter-PostEventWithParams");
    }

    /* JADX INFO: renamed from: j */
    public void m7467j() {
        C3861g.m19667b().m19717q("Android-AppRouter-PostEventWithoutParams");
    }
}
