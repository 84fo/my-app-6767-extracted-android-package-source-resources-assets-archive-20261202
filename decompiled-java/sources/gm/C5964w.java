package gm;

import android.util.Log;
import bi.C1336h;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0972f;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gm.w */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lgm/w;", BuildConfig.FLAVOR, "Lgm/b;", "local", "Lgm/v;", "remote", "<init>", "(Lgm/b;Lgm/v;)V", "Ljava/io/Serializable;", "d", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "c", "a", "Lgm/b;", "b", "Lgm/v;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5964w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5943b local;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5963v remote;

    /* JADX INFO: renamed from: gm.w$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)I"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2", m26366f = "Replicator.kt", m26367l = {RequestError.NO_DEV_KEY, 82}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Integer>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f23109t;

        /* JADX INFO: renamed from: u */
        public Object f23110u;

        /* JADX INFO: renamed from: v */
        public int f23111v;

        /* JADX INFO: renamed from: w */
        public int f23112w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f23113x;

        /* JADX INFO: renamed from: gm.w$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$2$1$1", m26366f = "Replicator.kt", m26367l = {54}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f23115t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C5964w f23116u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Achievement f23117v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C5964w c5964w, Achievement achievement, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f23116u = c5964w;
                this.f23117v = achievement;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f23116u, this.f23117v, interfaceC4681b);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objMo26245a;
                Object objM52691b;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f23115t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC5963v interfaceC5963v = this.f23116u.remote;
                    Achievement achievement = this.f23117v;
                    this.f23115t = 1;
                    objMo26245a = interfaceC5963v.mo26245a(achievement, this);
                    if (objMo26245a == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    objMo26245a = ((C13946n) obj).getValue();
                }
                Achievement achievement2 = this.f23117v;
                if (C13946n.m52697h(objMo26245a)) {
                    boolean zBooleanValue = ((Boolean) objMo26245a).booleanValue();
                    if (!zBooleanValue) {
                        Log.w("rbx.achievement.replicator", "remote grant of " + achievement2.getCodeName() + " failed");
                    }
                    if (C1336h.m7066a().mo7081C()) {
                        C5961t.f23095a.m26236n("remote", achievement2.getCodeName(), zBooleanValue);
                    }
                    String codeName = achievement2.getCodeName();
                    if (!zBooleanValue) {
                        codeName = null;
                    }
                    objM52691b = C13946n.m52691b(codeName);
                } else {
                    objM52691b = C13946n.m52691b(objMo26245a);
                }
                Achievement achievement3 = this.f23117v;
                Throwable thM52694e = C13946n.m52694e(objM52691b);
                if (thM52694e != null) {
                    Log.w("rbx.achievement.replicator", "granting " + achievement3.getCodeName() + " failed exceptionally", thM52694e);
                    objM52691b = C13946n.m52691b(null);
                }
                return C13946n.m52690a(objM52691b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>> interfaceC4681b) {
                return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<String>>) interfaceC4681b);
            }
        }

        /* JADX INFO: renamed from: gm.w$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14096b implements InterfaceC3920h<List<? extends Achievement>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f23118a;

            /* JADX INFO: renamed from: gm.w$b$b$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i f23119a;

                /* JADX INFO: renamed from: gm.w$b$b$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$invokeSuspend$$inlined$filter$1$2", m26366f = "Replicator.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit", m26369v = 1)
                public static final class C14097a extends AbstractC6007d {

                    /* JADX INFO: renamed from: A */
                    public int f23120A;

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f23121t;

                    /* JADX INFO: renamed from: u */
                    public int f23122u;

                    /* JADX INFO: renamed from: v */
                    public Object f23123v;

                    /* JADX INFO: renamed from: w */
                    public Object f23124w;

                    /* JADX INFO: renamed from: y */
                    public Object f23126y;

                    /* JADX INFO: renamed from: z */
                    public Object f23127z;

                    public C14097a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        this.f23121t = obj;
                        this.f23122u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3922i interfaceC3922i) {
                    this.f23119a = interfaceC3922i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p087dv.InterfaceC3922i
                public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                    C14097a c14097a;
                    if (interfaceC4681b instanceof C14097a) {
                        c14097a = (C14097a) interfaceC4681b;
                        int i10 = c14097a.f23122u;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14097a.f23122u = i10 - Integer.MIN_VALUE;
                        } else {
                            c14097a = new C14097a(interfaceC4681b);
                        }
                    } else {
                        c14097a = new C14097a(interfaceC4681b);
                    }
                    Object obj2 = c14097a.f23121t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14097a.f23122u;
                    if (i11 == 0) {
                        C13947o.m52701b(obj2);
                        InterfaceC3922i interfaceC3922i = this.f23119a;
                        if (!((List) obj).isEmpty()) {
                            c14097a.f23123v = C6015l.m26378a(obj);
                            c14097a.f23124w = C6015l.m26378a(c14097a);
                            c14097a.f23126y = C6015l.m26378a(obj);
                            c14097a.f23127z = C6015l.m26378a(interfaceC3922i);
                            c14097a.f23120A = 0;
                            c14097a.f23122u = 1;
                            if (interfaceC3922i.emit(obj, c14097a) == objM24843e) {
                                return objM24843e;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj2);
                    }
                    return Unit.f28062a;
                }
            }

            public C14096b(InterfaceC3920h interfaceC3920h) {
                this.f23118a = interfaceC3920h;
            }

            @Override // p087dv.InterfaceC3920h
            public Object collect(InterfaceC3922i<? super List<? extends Achievement>> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
                Object objCollect = this.f23118a.collect(new a(interfaceC3922i), interfaceC4681b);
                return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: gm.w$b$c */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class c implements InterfaceC3920h<List<? extends InterfaceC1049w0<? extends C13946n<? extends String>>>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f23128a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC1021p0 f23129b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C5964w f23130c;

            /* JADX INFO: renamed from: gm.w$b$c$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i f23131a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC1021p0 f23132b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C5964w f23133c;

                /* JADX INFO: renamed from: gm.w$b$c$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$invokeSuspend$$inlined$map$1$2", m26366f = "Replicator.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit", m26369v = 1)
                public static final class C14098a extends AbstractC6007d {

                    /* JADX INFO: renamed from: A */
                    public int f23134A;

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f23135t;

                    /* JADX INFO: renamed from: u */
                    public int f23136u;

                    /* JADX INFO: renamed from: v */
                    public Object f23137v;

                    /* JADX INFO: renamed from: x */
                    public Object f23139x;

                    /* JADX INFO: renamed from: y */
                    public Object f23140y;

                    /* JADX INFO: renamed from: z */
                    public Object f23141z;

                    public C14098a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        this.f23135t = obj;
                        this.f23136u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3922i interfaceC3922i, InterfaceC1021p0 interfaceC1021p0, C5964w c5964w) {
                    this.f23131a = interfaceC3922i;
                    this.f23132b = interfaceC1021p0;
                    this.f23133c = c5964w;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p087dv.InterfaceC3922i
                public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                    C14098a c14098a;
                    if (interfaceC4681b instanceof C14098a) {
                        c14098a = (C14098a) interfaceC4681b;
                        int i10 = c14098a.f23136u;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14098a.f23136u = i10 - Integer.MIN_VALUE;
                        } else {
                            c14098a = new C14098a(interfaceC4681b);
                        }
                    } else {
                        c14098a = new C14098a(interfaceC4681b);
                    }
                    Object obj2 = c14098a.f23135t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14098a.f23136u;
                    if (i11 == 0) {
                        C13947o.m52701b(obj2);
                        InterfaceC3922i interfaceC3922i = this.f23131a;
                        List list = (List) obj;
                        Log.i("rbx.achievement.replicator", "Syncing " + list + " achievements to remote");
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(C7222q.m30228u(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(C0997k.m5802b(this.f23132b, null, null, new a(this.f23133c, (Achievement) it.next(), null), 3, null));
                        }
                        c14098a.f23137v = C6015l.m26378a(obj);
                        c14098a.f23139x = C6015l.m26378a(c14098a);
                        c14098a.f23140y = C6015l.m26378a(obj);
                        c14098a.f23141z = C6015l.m26378a(interfaceC3922i);
                        c14098a.f23134A = 0;
                        c14098a.f23136u = 1;
                        if (interfaceC3922i.emit(arrayList, c14098a) == objM24843e) {
                            return objM24843e;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj2);
                    }
                    return Unit.f28062a;
                }
            }

            public c(InterfaceC3920h interfaceC3920h, InterfaceC1021p0 interfaceC1021p0, C5964w c5964w) {
                this.f23128a = interfaceC3920h;
                this.f23129b = interfaceC1021p0;
                this.f23130c = c5964w;
            }

            @Override // p087dv.InterfaceC3920h
            public Object collect(InterfaceC3922i<? super List<? extends InterfaceC1049w0<? extends C13946n<? extends String>>>> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
                Object objCollect = this.f23128a.collect(new a(interfaceC3922i, this.f23129b, this.f23130c), interfaceC4681b);
                return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: gm.w$b$d */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class d implements InterfaceC3920h<C13946n<? extends Unit>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3920h f23142a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC1021p0 f23143b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C5964w f23144c;

            /* JADX INFO: renamed from: gm.w$b$d$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i f23145a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC1021p0 f23146b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C5964w f23147c;

                /* JADX INFO: renamed from: gm.w$b$d$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$invokeSuspend$$inlined$map$2$2", m26366f = "Replicator.kt", m26367l = {52, 67, RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit", m26369v = 1)
                public static final class C14099a extends AbstractC6007d {

                    /* JADX INFO: renamed from: A */
                    public Object f23148A;

                    /* JADX INFO: renamed from: B */
                    public Object f23149B;

                    /* JADX INFO: renamed from: C */
                    public Object f23150C;

                    /* JADX INFO: renamed from: D */
                    public Object f23151D;

                    /* JADX INFO: renamed from: E */
                    public Object f23152E;

                    /* JADX INFO: renamed from: F */
                    public int f23153F;

                    /* JADX INFO: renamed from: G */
                    public int f23154G;

                    /* JADX INFO: renamed from: H */
                    public int f23155H;

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f23156t;

                    /* JADX INFO: renamed from: u */
                    public int f23157u;

                    /* JADX INFO: renamed from: v */
                    public Object f23158v;

                    /* JADX INFO: renamed from: x */
                    public Object f23160x;

                    /* JADX INFO: renamed from: y */
                    public Object f23161y;

                    /* JADX INFO: renamed from: z */
                    public Object f23162z;

                    public C14099a(InterfaceC4681b interfaceC4681b) {
                        super(interfaceC4681b);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        this.f23156t = obj;
                        this.f23157u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3922i interfaceC3922i, InterfaceC1021p0 interfaceC1021p0, C5964w c5964w) {
                    this.f23145a = interfaceC3922i;
                    this.f23146b = interfaceC1021p0;
                    this.f23147c = c5964w;
                }

                /* JADX WARN: Code duplicated, block: B:51:0x01c3 A[Catch: all -> 0x006f, TryCatch #3 {all -> 0x006f, blocks: (B:18:0x006a, B:49:0x01b4, B:51:0x01c3, B:52:0x01cb), top: B:71:0x006a }] */
                /* JADX WARN: Code duplicated, block: B:59:0x01eb  */
                /* JADX WARN: Code duplicated, block: B:8:0x0018  */
                /* JADX WARN: Code restructure failed: missing block: B:61:0x0220, code lost:
                
                    if (r4.emit(r0, r6) == r2) goto L62;
                 */
                @Override // p087dv.InterfaceC3922i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                    C14099a c14099a;
                    InterfaceC3922i interfaceC3922i;
                    InterfaceC1021p0 interfaceC1021p0;
                    int i10;
                    Object obj2;
                    Object obj3;
                    InterfaceC3922i interfaceC3922i2;
                    InterfaceC4681b interfaceC4681b2;
                    int i11;
                    int i12;
                    InterfaceC3922i interfaceC3922i3;
                    InterfaceC3922i interfaceC3922i4;
                    InterfaceC4681b interfaceC4681b3;
                    List list;
                    Object obj4;
                    InterfaceC4681b interfaceC4681b4;
                    Object obj5;
                    Object objM52691b;
                    Throwable thM52694e;
                    if (interfaceC4681b instanceof C14099a) {
                        c14099a = (C14099a) interfaceC4681b;
                        int i13 = c14099a.f23157u;
                        if ((i13 & Integer.MIN_VALUE) != 0) {
                            c14099a.f23157u = i13 - Integer.MIN_VALUE;
                        } else {
                            c14099a = new C14099a(interfaceC4681b);
                        }
                    } else {
                        c14099a = new C14099a(interfaceC4681b);
                    }
                    C14099a c14099a2 = c14099a;
                    Object objM5650a = c14099a2.f23156t;
                    Object objM24843e = C5447c.m24843e();
                    int i14 = c14099a2.f23157u;
                    try {
                        if (i14 == 0) {
                            C13947o.m52701b(objM5650a);
                            interfaceC3922i = this.f23145a;
                            List list2 = (List) obj;
                            interfaceC1021p0 = this.f23146b;
                            i10 = 0;
                            try {
                                C13946n.Companion companion = C13946n.INSTANCE;
                                c14099a2.f23158v = C6015l.m26378a(obj);
                                c14099a2.f23160x = C6015l.m26378a(c14099a2);
                                c14099a2.f23161y = C6015l.m26378a(obj);
                                c14099a2.f23162z = C6015l.m26378a(interfaceC3922i);
                                c14099a2.f23148A = interfaceC3922i;
                                c14099a2.f23149B = C6015l.m26378a(c14099a2);
                                c14099a2.f23150C = C6015l.m26378a(list2);
                                c14099a2.f23151D = C6015l.m26378a(interfaceC1021p0);
                                c14099a2.f23153F = 0;
                                c14099a2.f23154G = 0;
                                c14099a2.f23155H = 0;
                                c14099a2.f23157u = 1;
                                objM5650a = C0972f.m5650a(list2, c14099a2);
                                if (objM5650a != objM24843e) {
                                    obj2 = obj;
                                    obj3 = obj2;
                                    i11 = 0;
                                    i12 = 0;
                                    interfaceC3922i3 = interfaceC3922i;
                                    interfaceC3922i4 = interfaceC3922i3;
                                    interfaceC4681b3 = c14099a2;
                                    list = list2;
                                    interfaceC4681b2 = interfaceC4681b3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = obj;
                                obj3 = obj2;
                                interfaceC3922i2 = interfaceC3922i;
                                interfaceC4681b2 = c14099a2;
                                C13946n.Companion companion2 = C13946n.INSTANCE;
                                objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                                obj4 = obj3;
                                interfaceC4681b4 = interfaceC4681b2;
                                obj5 = obj2;
                            }
                            return objM24843e;
                        }
                        if (i14 == 1) {
                            i10 = c14099a2.f23155H;
                            i11 = c14099a2.f23154G;
                            int i15 = c14099a2.f23153F;
                            interfaceC1021p0 = (InterfaceC1021p0) c14099a2.f23151D;
                            List list3 = (List) c14099a2.f23150C;
                            InterfaceC4681b interfaceC4681b5 = (InterfaceC4681b) c14099a2.f23149B;
                            interfaceC3922i4 = (InterfaceC3922i) c14099a2.f23148A;
                            InterfaceC3922i interfaceC3922i5 = (InterfaceC3922i) c14099a2.f23162z;
                            obj3 = c14099a2.f23161y;
                            C14099a c14099a3 = (C14099a) c14099a2.f23160x;
                            obj2 = c14099a2.f23158v;
                            try {
                                C13947o.m52701b(objM5650a);
                                interfaceC4681b2 = c14099a3;
                                list = list3;
                                i12 = i15;
                                interfaceC4681b3 = interfaceC4681b5;
                                interfaceC3922i3 = interfaceC3922i5;
                            } catch (Throwable th3) {
                                th = th3;
                                interfaceC4681b2 = c14099a3;
                                i10 = i15;
                                interfaceC3922i2 = interfaceC3922i5;
                                interfaceC3922i = interfaceC3922i4;
                                C13946n.Companion companion3 = C13946n.INSTANCE;
                                objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                                obj4 = obj3;
                                interfaceC4681b4 = interfaceC4681b2;
                                obj5 = obj2;
                                thM52694e = C13946n.m52694e(objM52691b);
                                if (thM52694e != null) {
                                    Log.w("rbx.achievement.replicator", "Unable to mark achievements synced", thM52694e);
                                }
                                C13946n c13946nM52690a = C13946n.m52690a(objM52691b);
                                c14099a2.f23158v = C6015l.m26378a(obj5);
                                c14099a2.f23160x = C6015l.m26378a(interfaceC4681b4);
                                c14099a2.f23161y = C6015l.m26378a(obj4);
                                c14099a2.f23162z = C6015l.m26378a(interfaceC3922i2);
                                c14099a2.f23148A = null;
                                c14099a2.f23149B = null;
                                c14099a2.f23150C = null;
                                c14099a2.f23151D = null;
                                c14099a2.f23152E = null;
                                c14099a2.f23153F = i10;
                                c14099a2.f23157u = 3;
                            }
                        } else if (i14 == 2) {
                            i10 = c14099a2.f23153F;
                            interfaceC3922i = (InterfaceC3922i) c14099a2.f23148A;
                            interfaceC3922i2 = (InterfaceC3922i) c14099a2.f23162z;
                            obj4 = c14099a2.f23161y;
                            interfaceC4681b4 = (C14099a) c14099a2.f23160x;
                            obj5 = c14099a2.f23158v;
                            try {
                                C13947o.m52701b(objM5650a);
                                Log.i("rbx.achievement.replicator", "All achievements marked.");
                                if (C1336h.m7066a().mo7081C()) {
                                    C5961t.f23095a.m26237o("remote", true);
                                }
                                objM52691b = C13946n.m52691b(Unit.f28062a);
                            } catch (Throwable th4) {
                                th = th4;
                                obj3 = obj4;
                                obj2 = obj5;
                                interfaceC4681b2 = interfaceC4681b4;
                                C13946n.Companion companion4 = C13946n.INSTANCE;
                                objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                                obj4 = obj3;
                                interfaceC4681b4 = interfaceC4681b2;
                                obj5 = obj2;
                            }
                            thM52694e = C13946n.m52694e(objM52691b);
                            if (thM52694e != null) {
                                Log.w("rbx.achievement.replicator", "Unable to mark achievements synced", thM52694e);
                            }
                            C13946n c13946nM52690a2 = C13946n.m52690a(objM52691b);
                            c14099a2.f23158v = C6015l.m26378a(obj5);
                            c14099a2.f23160x = C6015l.m26378a(interfaceC4681b4);
                            c14099a2.f23161y = C6015l.m26378a(obj4);
                            c14099a2.f23162z = C6015l.m26378a(interfaceC3922i2);
                            c14099a2.f23148A = null;
                            c14099a2.f23149B = null;
                            c14099a2.f23150C = null;
                            c14099a2.f23151D = null;
                            c14099a2.f23152E = null;
                            c14099a2.f23153F = i10;
                            c14099a2.f23157u = 3;
                        } else {
                            if (i14 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C13947o.m52701b(objM5650a);
                        }
                        return Unit.f28062a;
                        List list4 = list;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = ((Iterable) objM5650a).iterator();
                        while (it.hasNext()) {
                            Object value = ((C13946n) it.next()).getValue();
                            if (C13946n.m52696g(value)) {
                                value = null;
                            }
                            Iterator<T> it2 = it;
                            String str = (String) value;
                            if (str != null) {
                                arrayList.add(str);
                            }
                            it = it2;
                        }
                        Log.i("rbx.achievement.replicator", "Marking " + arrayList.size() + " achievements synced");
                        InterfaceC5943b interfaceC5943b = this.f23147c.local;
                        c14099a2.f23158v = C6015l.m26378a(obj2);
                        c14099a2.f23160x = C6015l.m26378a(interfaceC4681b2);
                        c14099a2.f23161y = C6015l.m26378a(obj3);
                        c14099a2.f23162z = C6015l.m26378a(interfaceC3922i3);
                        c14099a2.f23148A = interfaceC3922i4;
                        c14099a2.f23149B = C6015l.m26378a(interfaceC4681b3);
                        c14099a2.f23150C = C6015l.m26378a(list4);
                        c14099a2.f23151D = C6015l.m26378a(interfaceC1021p0);
                        c14099a2.f23152E = C6015l.m26378a(arrayList);
                        c14099a2.f23153F = i12;
                        c14099a2.f23154G = i11;
                        c14099a2.f23155H = i10;
                        c14099a2.f23157u = 2;
                        if (InterfaceC5943b.m26209f(interfaceC5943b, arrayList, null, c14099a2, 2, null) != objM24843e) {
                            i10 = i12;
                            obj4 = obj3;
                            interfaceC4681b4 = interfaceC4681b2;
                            interfaceC3922i2 = interfaceC3922i3;
                            interfaceC3922i = interfaceC3922i4;
                            obj5 = obj2;
                            Log.i("rbx.achievement.replicator", "All achievements marked.");
                            if (C1336h.m7066a().mo7081C()) {
                                C5961t.f23095a.m26237o("remote", true);
                            }
                            objM52691b = C13946n.m52691b(Unit.f28062a);
                            thM52694e = C13946n.m52694e(objM52691b);
                            if (thM52694e != null) {
                                Log.w("rbx.achievement.replicator", "Unable to mark achievements synced", thM52694e);
                            }
                            C13946n c13946nM52690a3 = C13946n.m52690a(objM52691b);
                            c14099a2.f23158v = C6015l.m26378a(obj5);
                            c14099a2.f23160x = C6015l.m26378a(interfaceC4681b4);
                            c14099a2.f23161y = C6015l.m26378a(obj4);
                            c14099a2.f23162z = C6015l.m26378a(interfaceC3922i2);
                            c14099a2.f23148A = null;
                            c14099a2.f23149B = null;
                            c14099a2.f23150C = null;
                            c14099a2.f23151D = null;
                            c14099a2.f23152E = null;
                            c14099a2.f23153F = i10;
                            c14099a2.f23157u = 3;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        i10 = i12;
                        interfaceC3922i2 = interfaceC3922i3;
                        interfaceC3922i = interfaceC3922i4;
                        C13946n.Companion companion5 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                        obj4 = obj3;
                        interfaceC4681b4 = interfaceC4681b2;
                        obj5 = obj2;
                    }
                    return objM24843e;
                }
            }

            public d(InterfaceC3920h interfaceC3920h, InterfaceC1021p0 interfaceC1021p0, C5964w c5964w) {
                this.f23142a = interfaceC3920h;
                this.f23143b = interfaceC1021p0;
                this.f23144c = c5964w;
            }

            @Override // p087dv.InterfaceC3920h
            public Object collect(InterfaceC3922i<? super C13946n<? extends Unit>> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
                Object objCollect = this.f23142a.collect(new a(interfaceC3922i, this.f23143b, this.f23144c), interfaceC4681b);
                return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
            }
        }

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = C5964w.this.new b(interfaceC4681b);
            bVar.f23113x = obj;
            return bVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Integer> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00f5, code lost:
        
            if (p087dv.C3924j.m20008i(r5, r11) == r1) goto L35;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Integer num;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f23113x;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f23112w;
            if (i10 != 0) {
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return C6005b.m26363c(Log.i("rbx.achievement.replicator", "Finished local to remote achievement sync"));
            }
            C13947o.m52701b(obj);
            Log.i("rbx.achievement.replicator", "Starting local to remote achievement sync");
            InterfaceC5943b interfaceC5943b = C5964w.this.local;
            this.f23113x = interfaceC1021p0;
            this.f23112w = 1;
            obj = interfaceC5943b.mo16469c(this);
            if (obj != objM24843e) {
            }
            return objM24843e;
            List list = (List) obj;
            List list2 = list;
            Iterator it = list2.iterator();
            if (it.hasNext()) {
                Integer numM26363c = C6005b.m26363c(((Achievement) it.next()).getId());
                while (it.hasNext()) {
                    Integer numM26363c2 = C6005b.m26363c(((Achievement) it.next()).getId());
                    if (numM26363c.compareTo(numM26363c2) < 0) {
                        numM26363c = numM26363c2;
                    }
                }
                num = numM26363c;
            } else {
                num = null;
            }
            int iIntValue = num != null ? num.intValue() : 0;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (((Achievement) obj2).getSyncedTs() == null) {
                    arrayList.add(obj2);
                }
            }
            d dVar = new d(new c(new C14096b(C3924j.m19981C(C3924j.m20023x(arrayList), C3924j.m20010k(C5964w.this.local.mo16468b(iIntValue)))), interfaceC1021p0, C5964w.this), interfaceC1021p0, C5964w.this);
            this.f23113x = C6015l.m26378a(interfaceC1021p0);
            this.f23109t = C6015l.m26378a(list);
            this.f23110u = C6015l.m26378a(arrayList);
            this.f23111v = iIntValue;
            this.f23112w = 2;
        }
    }

    /* JADX INFO: renamed from: gm.w$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ljava/io/Serializable;", "<anonymous>", "(Lav/p0;)Ljava/io/Serializable;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.achievement.Replicator$syncRemoteToLocal$2", m26366f = "Replicator.kt", m26367l = {25, 31}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Serializable>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f23163t;

        /* JADX INFO: renamed from: u */
        public Object f23164u;

        /* JADX INFO: renamed from: v */
        public int f23165v;

        /* JADX INFO: renamed from: w */
        public int f23166w;

        /* JADX INFO: renamed from: x */
        public int f23167x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f23168y;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C5964w.this.new c(interfaceC4681b);
            cVar.f23168y = obj;
            return cVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Serializable> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
        
            if (r2.mo16470d(r7, r6) == r1) goto L22;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            Object objMo26246b;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f23168y;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f23167x;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC5963v interfaceC5963v = C5964w.this.remote;
                    this.f23168y = interfaceC1021p0;
                    this.f23167x = 1;
                    objMo26246b = interfaceC5963v.mo26246b(this);
                    if (objMo26246b != objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                    objMo26246b = ((C13946n) obj).getValue();
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                objM52691b = C13946n.m52691b(Unit.f28062a);
                Throwable thM52694e = C13946n.m52694e(objM52691b);
                if (thM52694e != null) {
                    Log.w("rbx.achievement.replicator", "Unable to replicate remote achievements locally", thM52694e);
                }
                return C13946n.m52690a(objM52691b);
                C5964w c5964w = C5964w.this;
                Throwable thM52694e2 = C13946n.m52694e(objMo26246b);
                if (thM52694e2 != null) {
                    return C6005b.m26363c(Log.w("rbx.achievement.replicator", "Unable to gather remote achievements", thM52694e2));
                }
                List<RemoteAchievement> list = (List) objMo26246b;
                InterfaceC5943b interfaceC5943b = c5964w.local;
                this.f23168y = C6015l.m26378a(interfaceC1021p0);
                this.f23163t = C6015l.m26378a(list);
                this.f23164u = C6015l.m26378a(interfaceC1021p0);
                this.f23165v = 0;
                this.f23166w = 0;
                this.f23167x = 2;
            } catch (Throwable th2) {
                C13946n.Companion companion = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
        }
    }

    public C5964w(@NotNull InterfaceC5943b local, @NotNull InterfaceC5963v remote) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        this.local = local;
        this.remote = remote;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Object m26249c(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new b(null), interfaceC4681b);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Object m26250d(@NotNull InterfaceC4681b<? super Serializable> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new c(null), interfaceC4681b);
    }
}
