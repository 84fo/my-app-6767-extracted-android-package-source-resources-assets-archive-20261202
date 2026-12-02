package com.google.firebase.concurrent;

import ag.InterfaceC0177b;
import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p293mf.InterfaceC8055a;
import p293mf.InterfaceC8056b;
import p293mf.InterfaceC8057c;
import p293mf.InterfaceC8058d;
import p335of.C9643c;
import p335of.C9648e0;
import p335of.C9668x;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import pf.ScheduledExecutorServiceC10035o;
import pf.ThreadFactoryC10022b;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    public static final C9668x<ScheduledExecutorService> f11246a = new C9668x<>(new InterfaceC0177b() { // from class: pf.q
        @Override // ag.InterfaceC0177b
        public final Object get() {
            return ExecutorsRegistrar.m14760m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.m14758k("Firebase Background", 10, ExecutorsRegistrar.m14756i())));
        }
    });

    /* JADX INFO: renamed from: b */
    public static final C9668x<ScheduledExecutorService> f11247b = new C9668x<>(new InterfaceC0177b() { // from class: pf.r
        @Override // ag.InterfaceC0177b
        public final Object get() {
            return ExecutorsRegistrar.m14760m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.m14758k("Firebase Lite", 0, ExecutorsRegistrar.m14759l())));
        }
    });

    /* JADX INFO: renamed from: c */
    public static final C9668x<ScheduledExecutorService> f11248c = new C9668x<>(new InterfaceC0177b() { // from class: pf.s
        @Override // ag.InterfaceC0177b
        public final Object get() {
            return ExecutorsRegistrar.m14760m(Executors.newCachedThreadPool(ExecutorsRegistrar.m14757j("Firebase Blocking", 11)));
        }
    });

    /* JADX INFO: renamed from: d */
    public static final C9668x<ScheduledExecutorService> f11249d = new C9668x<>(new InterfaceC0177b() { // from class: pf.t
        @Override // ag.InterfaceC0177b
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.m14757j("Firebase Scheduler", 0));
        }
    });

    /* JADX INFO: renamed from: i */
    public static StrictMode.ThreadPolicy m14756i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    /* JADX INFO: renamed from: j */
    public static ThreadFactory m14757j(String str, int i10) {
        return new ThreadFactoryC10022b(str, i10, null);
    }

    /* JADX INFO: renamed from: k */
    public static ThreadFactory m14758k(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return new ThreadFactoryC10022b(str, i10, threadPolicy);
    }

    /* JADX INFO: renamed from: l */
    public static StrictMode.ThreadPolicy m14759l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: renamed from: m */
    public static ScheduledExecutorService m14760m(ExecutorService executorService) {
        return new ScheduledExecutorServiceC10035o(executorService, f11249d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C9643c<?>> getComponents() {
        return Arrays.asList(C9643c.m38615f(C9648e0.m38653a(InterfaceC8055a.class, ScheduledExecutorService.class), C9648e0.m38653a(InterfaceC8055a.class, ExecutorService.class), C9648e0.m38653a(InterfaceC8055a.class, Executor.class)).m38633f(new InterfaceC9651g() { // from class: pf.u
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return ExecutorsRegistrar.f11246a.get();
            }
        }).m38631d(), C9643c.m38615f(C9648e0.m38653a(InterfaceC8056b.class, ScheduledExecutorService.class), C9648e0.m38653a(InterfaceC8056b.class, ExecutorService.class), C9648e0.m38653a(InterfaceC8056b.class, Executor.class)).m38633f(new InterfaceC9651g() { // from class: pf.v
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return ExecutorsRegistrar.f11248c.get();
            }
        }).m38631d(), C9643c.m38615f(C9648e0.m38653a(InterfaceC8057c.class, ScheduledExecutorService.class), C9648e0.m38653a(InterfaceC8057c.class, ExecutorService.class), C9648e0.m38653a(InterfaceC8057c.class, Executor.class)).m38633f(new InterfaceC9651g() { // from class: pf.w
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return ExecutorsRegistrar.f11247b.get();
            }
        }).m38631d(), C9643c.m38614e(C9648e0.m38653a(InterfaceC8058d.class, Executor.class)).m38633f(new InterfaceC9651g() { // from class: pf.x
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return EnumC10021a0.INSTANCE;
            }
        }).m38631d());
    }
}
