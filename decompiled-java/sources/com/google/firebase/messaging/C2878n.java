package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p197ig.C6513b;
import p197ig.EnumC6514c;
import p526w9.ThreadFactoryC12519b;

/* JADX INFO: renamed from: com.google.firebase.messaging.n */
/* JADX INFO: loaded from: classes2.dex */
public class C2878n {
    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: a */
    public static Executor m14990a(String str) {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC12519b(str));
    }

    /* JADX INFO: renamed from: b */
    public static Executor m14991b() {
        return m14990a("Firebase-Messaging-File-Io");
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: c */
    public static ScheduledExecutorService m14992c() {
        return new ScheduledThreadPoolExecutor(1, new ThreadFactoryC12519b("Firebase-Messaging-Init"));
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: d */
    public static ExecutorService m14993d() {
        return C6513b.m27858a().mo27857a(new ThreadFactoryC12519b("Firebase-Messaging-Intent-Handle"), EnumC6514c.HIGH_SPEED);
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: e */
    public static ExecutorService m14994e() {
        return Executors.newSingleThreadExecutor(new ThreadFactoryC12519b("Firebase-Messaging-Network-Io"));
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: f */
    public static ExecutorService m14995f() {
        return Executors.newSingleThreadExecutor(new ThreadFactoryC12519b("Firebase-Messaging-Task"));
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: g */
    public static ScheduledExecutorService m14996g() {
        return new ScheduledThreadPoolExecutor(1, new ThreadFactoryC12519b("Firebase-Messaging-Topics-Io"));
    }
}
