package com.snapchat.djinni;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class NativeObjectManager {
    private final ReferenceQueue<Object> mReferenceQueue;
    private final ConcurrentHashMap<C3195c, Boolean> mReferences;
    private final Thread mThread;

    /* JADX INFO: renamed from: com.snapchat.djinni.NativeObjectManager$a */
    public class C3193a extends Thread {
        public C3193a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Reference referenceRemove = NativeObjectManager.this.mReferenceQueue.remove();
                    if (referenceRemove == null) {
                        return;
                    }
                    C3195c c3195c = (C3195c) referenceRemove;
                    if (((Boolean) NativeObjectManager.this.mReferences.remove(c3195c)).booleanValue()) {
                        try {
                            c3195c.m16590a();
                        } catch (Exception e10) {
                            System.out.println("Exception in native cleanup: " + e10.getCause());
                        }
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.snapchat.djinni.NativeObjectManager$b */
    public static class C3194b {

        /* JADX INFO: renamed from: a */
        public static final NativeObjectManager f12922a = new NativeObjectManager();
    }

    /* JADX INFO: renamed from: com.snapchat.djinni.NativeObjectManager$c */
    public static class C3195c extends PhantomReference<Object> {

        /* JADX INFO: renamed from: a */
        public final long f12923a;

        /* JADX INFO: renamed from: b */
        public final Method f12924b;

        public C3195c(Object obj, Class<?> cls, long j10, ReferenceQueue<? super Object> referenceQueue) {
            super(obj, referenceQueue);
            this.f12923a = j10;
            this.f12924b = cls.getMethod("nativeDestroy", Long.TYPE);
        }

        /* JADX INFO: renamed from: a */
        public void m16590a() throws IllegalAccessException, InvocationTargetException {
            this.f12924b.invoke(null, Long.valueOf(this.f12923a));
        }
    }

    public static void register(Object obj, long j10) {
        register(obj, obj.getClass(), j10);
    }

    public static void stop() {
        C3194b.f12922a.mThread.interrupt();
    }

    private NativeObjectManager() {
        this.mReferenceQueue = new ReferenceQueue<>();
        this.mReferences = new ConcurrentHashMap<>();
        C3193a c3193a = new C3193a("NativeObjectManager");
        this.mThread = c3193a;
        c3193a.setPriority(4);
        c3193a.start();
    }

    public static void register(Object obj, Class<?> cls, long j10) {
        Object obj2;
        try {
            NativeObjectManager nativeObjectManager = C3194b.f12922a;
            obj2 = obj;
            try {
                nativeObjectManager.mReferences.put(new C3195c(obj2, cls, j10, nativeObjectManager.mReferenceQueue), Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                throw new RuntimeException("failed to register object of type " + obj2.getClass().getName() + " no static method nativeDestroy() found");
            }
        } catch (NoSuchMethodException unused2) {
            obj2 = obj;
        }
    }
}
