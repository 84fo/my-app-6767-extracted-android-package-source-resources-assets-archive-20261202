package com.google.firebase.messaging;

import p174hg.C6195a;
import p174hg.C6196b;
import p477uf.InterfaceC11687a;
import p477uf.InterfaceC11688b;
import tf.C11370d;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import wf.C12573a;

/* JADX INFO: renamed from: com.google.firebase.messaging.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C2843a implements InterfaceC11687a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC11687a f11271a = new C2843a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a */
    public static final class a implements InterfaceC11371e<C6195a> {

        /* JADX INFO: renamed from: a */
        public static final a f11272a = new a();

        /* JADX INFO: renamed from: b */
        public static final C11370d f11273b = C11370d.m44445a("projectNumber").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        /* JADX INFO: renamed from: c */
        public static final C11370d f11274c = C11370d.m44445a("messageId").m44450b(C12573a.m48127b().m48129c(2).m48128a()).m44449a();

        /* JADX INFO: renamed from: d */
        public static final C11370d f11275d = C11370d.m44445a("instanceId").m44450b(C12573a.m48127b().m48129c(3).m48128a()).m44449a();

        /* JADX INFO: renamed from: e */
        public static final C11370d f11276e = C11370d.m44445a("messageType").m44450b(C12573a.m48127b().m48129c(4).m48128a()).m44449a();

        /* JADX INFO: renamed from: f */
        public static final C11370d f11277f = C11370d.m44445a("sdkPlatform").m44450b(C12573a.m48127b().m48129c(5).m48128a()).m44449a();

        /* JADX INFO: renamed from: g */
        public static final C11370d f11278g = C11370d.m44445a("packageName").m44450b(C12573a.m48127b().m48129c(6).m48128a()).m44449a();

        /* JADX INFO: renamed from: h */
        public static final C11370d f11279h = C11370d.m44445a("collapseKey").m44450b(C12573a.m48127b().m48129c(7).m48128a()).m44449a();

        /* JADX INFO: renamed from: i */
        public static final C11370d f11280i = C11370d.m44445a("priority").m44450b(C12573a.m48127b().m48129c(8).m48128a()).m44449a();

        /* JADX INFO: renamed from: j */
        public static final C11370d f11281j = C11370d.m44445a("ttl").m44450b(C12573a.m48127b().m48129c(9).m48128a()).m44449a();

        /* JADX INFO: renamed from: k */
        public static final C11370d f11282k = C11370d.m44445a("topic").m44450b(C12573a.m48127b().m48129c(10).m48128a()).m44449a();

        /* JADX INFO: renamed from: l */
        public static final C11370d f11283l = C11370d.m44445a("bulkId").m44450b(C12573a.m48127b().m48129c(11).m48128a()).m44449a();

        /* JADX INFO: renamed from: m */
        public static final C11370d f11284m = C11370d.m44445a("event").m44450b(C12573a.m48127b().m48129c(12).m48128a()).m44449a();

        /* JADX INFO: renamed from: n */
        public static final C11370d f11285n = C11370d.m44445a("analyticsLabel").m44450b(C12573a.m48127b().m48129c(13).m48128a()).m44449a();

        /* JADX INFO: renamed from: o */
        public static final C11370d f11286o = C11370d.m44445a("campaignId").m44450b(C12573a.m48127b().m48129c(14).m48128a()).m44449a();

        /* JADX INFO: renamed from: p */
        public static final C11370d f11287p = C11370d.m44445a("composerLabel").m44450b(C12573a.m48127b().m48129c(15).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C6195a c6195a, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f11273b, c6195a.m26857l());
            interfaceC11372f.add(f11274c, c6195a.m26853h());
            interfaceC11372f.add(f11275d, c6195a.m26852g());
            interfaceC11372f.add(f11276e, c6195a.m26854i());
            interfaceC11372f.add(f11277f, c6195a.m26858m());
            interfaceC11372f.add(f11278g, c6195a.m26855j());
            interfaceC11372f.add(f11279h, c6195a.m26849d());
            interfaceC11372f.add(f11280i, c6195a.m26856k());
            interfaceC11372f.add(f11281j, c6195a.m26860o());
            interfaceC11372f.add(f11282k, c6195a.m26859n());
            interfaceC11372f.add(f11283l, c6195a.m26847b());
            interfaceC11372f.add(f11284m, c6195a.m26851f());
            interfaceC11372f.add(f11285n, c6195a.m26846a());
            interfaceC11372f.add(f11286o, c6195a.m26848c());
            interfaceC11372f.add(f11287p, c6195a.m26850e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$b */
    public static final class b implements InterfaceC11371e<C6196b> {

        /* JADX INFO: renamed from: a */
        public static final b f11288a = new b();

        /* JADX INFO: renamed from: b */
        public static final C11370d f11289b = C11370d.m44445a("messagingClientEvent").m44450b(C12573a.m48127b().m48129c(1).m48128a()).m44449a();

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(C6196b c6196b, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f11289b, c6196b.m26879a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$c */
    public static final class c implements InterfaceC11371e<AbstractC2868i0> {

        /* JADX INFO: renamed from: a */
        public static final c f11290a = new c();

        /* JADX INFO: renamed from: b */
        public static final C11370d f11291b = C11370d.m44446d("messagingClientEventExtension");

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AbstractC2868i0 abstractC2868i0, InterfaceC11372f interfaceC11372f) {
            interfaceC11372f.add(f11291b, abstractC2868i0.m14958b());
        }
    }

    @Override // p477uf.InterfaceC11687a
    public void configure(InterfaceC11688b<?> interfaceC11688b) {
        interfaceC11688b.registerEncoder(AbstractC2868i0.class, c.f11290a);
        interfaceC11688b.registerEncoder(C6196b.class, b.f11288a);
        interfaceC11688b.registerEncoder(C6195a.class, a.f11272a);
    }
}
