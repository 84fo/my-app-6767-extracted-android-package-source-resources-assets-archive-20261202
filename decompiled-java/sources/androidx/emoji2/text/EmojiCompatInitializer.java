package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import androidx.p637lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p005a4.C0067b;
import p264l5.C7436a;
import p264l5.InterfaceC7437b;
import p467u2.C11592o;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC7437b<Boolean> {

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    public class C0664a implements InterfaceC0690f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC0702l f2850a;

        public C0664a(AbstractC0702l abstractC0702l) {
            this.f2850a = abstractC0702l;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onResume(@NonNull InterfaceC0716s interfaceC0716s) {
            EmojiCompatInitializer.this.m3488d();
            this.f2850a.mo3681d(this);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    public static class C0665b extends C0670c.c {
        public C0665b(Context context) {
            super(new C0666c(context));
            m3535b(1);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    public static class C0666c implements C0670c.h {

        /* JADX INFO: renamed from: a */
        public final Context f2852a;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c$a */
        public class a extends C0670c.i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0670c.i f2853a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ThreadPoolExecutor f2854b;

            public a(C0670c.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f2853a = iVar;
                this.f2854b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.C0670c.i
            /* JADX INFO: renamed from: a */
            public void mo3492a(Throwable th2) {
                try {
                    this.f2853a.mo3492a(th2);
                } finally {
                    this.f2854b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.C0670c.i
            /* JADX INFO: renamed from: b */
            public void mo3493b(@NonNull C0673f c0673f) {
                try {
                    this.f2853a.mo3493b(c0673f);
                } finally {
                    this.f2854b.shutdown();
                }
            }
        }

        public C0666c(Context context) {
            this.f2852a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.C0670c.h
        /* JADX INFO: renamed from: a */
        public void mo3490a(@NonNull final C0670c.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorM152b = C0067b.m152b("EmojiCompatInitializer");
            threadPoolExecutorM152b.execute(new Runnable() { // from class: a4.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f141a.m3491c(iVar, threadPoolExecutorM152b);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public void m3491c(@NonNull C0670c.i iVar, @NonNull ThreadPoolExecutor threadPoolExecutor) {
            try {
                C0672e c0672eM3494a = C0668a.m3494a(this.f2852a);
                if (c0672eM3494a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                c0672eM3494a.m3560c(threadPoolExecutor);
                c0672eM3494a.m3534a().mo3490a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th2) {
                iVar.mo3492a(th2);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$d */
    public static class RunnableC0667d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                C11592o.m45002a("EmojiCompat.EmojiCompatInitializer.run");
                if (C0670c.m3514i()) {
                    C0670c.m3510c().m3519l();
                }
            } finally {
                C11592o.m45003b();
            }
        }
    }

    @Override // p264l5.InterfaceC7437b
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC7437b<?>>> mo3485a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p264l5.InterfaceC7437b
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean create(@NonNull Context context) {
        C0670c.m3513h(new C0665b(context));
        m3487c(context);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: c */
    public void m3487c(@NonNull Context context) {
        AbstractC0702l abstractC0702lMo3649a = ((InterfaceC0716s) C7436a.m31021e(context).m31026f(ProcessLifecycleInitializer.class)).mo3649a();
        abstractC0702lMo3649a.mo3678a(new C0664a(abstractC0702lMo3649a));
    }

    /* JADX INFO: renamed from: d */
    public void m3488d() {
        C0067b.m153c().postDelayed(new RunnableC0667d(), 500L);
    }
}
