package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.C3923i0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: androidx.room.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u00017\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140\u00132\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0014048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010>¨\u0006@"}, m29992d2 = {"Landroidx/room/d;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "name", "Landroidx/room/c;", "invalidationTracker", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/room/c;)V", "Landroid/content/Intent;", "serviceIntent", BuildConfig.FLAVOR, "k", "(Landroid/content/Intent;)V", "l", "()V", BuildConfig.FLAVOR, "resolvedTableNames", "Ldv/h;", BuildConfig.FLAVOR, "h", "([Ljava/lang/String;)Ldv/h;", "j", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "Landroidx/room/c;", "i", "()Landroidx/room/c;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "appContext", "Lav/p0;", "d", "Lav/p0;", "coroutineScope", "Ljava/util/concurrent/atomic/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "stopped", BuildConfig.FLAVOR, "f", "I", "clientId", "Landroidx/room/b;", "g", "Landroidx/room/b;", "invalidationService", "Ldv/b0;", "Ldv/b0;", "invalidatedTables", "androidx/room/d$c", "Landroidx/room/d$c;", "observer", "Landroidx/room/a;", "Landroidx/room/a;", "invalidationCallback", "Landroid/content/ServiceConnection;", "Landroid/content/ServiceConnection;", "serviceConnection", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0812d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0811c invalidationTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean stopped;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int clientId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0810b invalidationService;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3909b0<Set<String>> invalidatedTables;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final c observer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0809a invalidationCallback;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ServiceConnection serviceConnection;

    /* JADX INFO: renamed from: androidx.room.d$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements InterfaceC3920h<Set<? extends String>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f3730a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String[] f3731b;

        /* JADX INFO: renamed from: androidx.room.d$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "R", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
        public static final class C13992a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f3732a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String[] f3733b;

            /* JADX INFO: renamed from: androidx.room.d$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", m26366f = "MultiInstanceInvalidationClient.android.kt", m26367l = {235}, m26368m = "emit")
            public static final class C13993a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f3734t;

                /* JADX INFO: renamed from: u */
                public int f3735u;

                public C13993a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f3734t = obj;
                    this.f3735u |= Integer.MIN_VALUE;
                    return C13992a.this.emit(null, this);
                }
            }

            public C13992a(InterfaceC3922i interfaceC3922i, String[] strArr) {
                this.f3732a = interfaceC3922i;
                this.f3733b = strArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            @Nullable
            public final Object emit(Object obj, @NotNull InterfaceC4681b interfaceC4681b) {
                C13993a c13993a;
                if (interfaceC4681b instanceof C13993a) {
                    c13993a = (C13993a) interfaceC4681b;
                    int i10 = c13993a.f3735u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c13993a.f3735u = i10 - Integer.MIN_VALUE;
                    } else {
                        c13993a = new C13993a(interfaceC4681b);
                    }
                } else {
                    c13993a = new C13993a(interfaceC4681b);
                }
                Object obj2 = c13993a.f3734t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c13993a.f3735u;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i interfaceC3922i = this.f3732a;
                    Set set = (Set) obj;
                    Set setM30226b = C7221p0.m30226b();
                    for (String str : this.f3733b) {
                        Iterator<T> it = set.iterator();
                        while (it.hasNext()) {
                            if (C7318x.m30622E(str, (String) it.next(), true)) {
                                setM30226b.add(str);
                            }
                        }
                    }
                    Set setM30225a = C7221p0.m30225a(setM30226b);
                    if (setM30225a.isEmpty()) {
                        setM30225a = null;
                    }
                    if (setM30225a != null) {
                        c13993a.f3735u = 1;
                        if (interfaceC3922i.emit(setM30225a, c13993a) == objM24843e) {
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

        public a(InterfaceC3920h interfaceC3920h, String[] strArr) {
            this.f3730a = interfaceC3920h;
            this.f3731b = strArr;
        }

        @Override // p087dv.InterfaceC3920h
        @Nullable
        public Object collect(@NotNull InterfaceC3922i<? super Set<? extends String>> interfaceC3922i, @NotNull InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f3730a.collect(new C13992a(interfaceC3922i, this.f3731b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.d$b */
    @Metadata(m29991d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"androidx/room/d$b", "Landroidx/room/a$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tables", BuildConfig.FLAVOR, "C", "([Ljava/lang/String;)V", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b extends InterfaceC0809a.a {

        /* JADX INFO: renamed from: androidx.room.d$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", m26366f = "MultiInstanceInvalidationClient.android.kt", m26367l = {87}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f3738t;

            /* JADX INFO: renamed from: u */
            public int f3739u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String[] f3740v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ C0812d f3741w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String[] strArr, C0812d c0812d, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f3740v = strArr;
                this.f3741w = c0812d;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f3740v, this.f3741w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Set<String> set;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f3739u;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    String[] strArr = this.f3740v;
                    Set<String> setM30234g = C7223q0.m30234g(Arrays.copyOf(strArr, strArr.length));
                    InterfaceC3909b0 interfaceC3909b0 = this.f3741w.invalidatedTables;
                    this.f3738t = setM30234g;
                    this.f3739u = 1;
                    if (interfaceC3909b0.emit(setM30234g, this) == objM24843e) {
                        return objM24843e;
                    }
                    set = setM30234g;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    set = (Set) this.f3738t;
                    C13947o.m52701b(obj);
                }
                this.f3741w.getInvalidationTracker().m4863q(set);
                return Unit.f28062a;
            }
        }

        public b() {
        }

        @Override // androidx.room.InterfaceC0809a
        /* JADX INFO: renamed from: C */
        public void mo4840C(String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            C0997k.m5804d(C0812d.this.coroutineScope, null, null, new a(tables, C0812d.this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: androidx.room.d$c */
    @Metadata(m29991d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m29992d2 = {"androidx/room/d$c", "Landroidx/room/c$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tables", BuildConfig.FLAVOR, "c", "(Ljava/util/Set;)V", BuildConfig.FLAVOR, "b", "()Z", "isRemote", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c extends C0811c.b {
        public c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.C0811c.b
        /* JADX INFO: renamed from: b */
        public boolean mo4872b() {
            return true;
        }

        @Override // androidx.room.C0811c.b
        /* JADX INFO: renamed from: c */
        public void mo4873c(Set<String> tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            if (C0812d.this.stopped.get()) {
                return;
            }
            try {
                InterfaceC0810b interfaceC0810b = C0812d.this.invalidationService;
                if (interfaceC0810b != null) {
                    interfaceC0810b.mo4836J0(C0812d.this.clientId, (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.d$d */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"androidx/room/d$d", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "service", BuildConfig.FLAVOR, "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class d implements ServiceConnection {
        public d() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            C0812d.this.invalidationService = InterfaceC0810b.a.m4842r2(service);
            C0812d.this.m4885j();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            C0812d.this.invalidationService = null;
        }
    }

    public C0812d(@NotNull Context context, @NotNull String name, @NotNull C0811c invalidationTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        this.name = name;
        this.invalidationTracker = invalidationTracker;
        this.appContext = context.getApplicationContext();
        this.coroutineScope = invalidationTracker.getDatabase().m50020s();
        this.stopped = new AtomicBoolean(true);
        this.invalidatedTables = C3923i0.m19972a(0, 0, EnumC3461a.SUSPEND);
        this.observer = new c(invalidationTracker.getTableNames());
        this.invalidationCallback = new b();
        this.serviceConnection = new d();
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final InterfaceC3920h<Set<String>> m4883h(@NotNull String[] resolvedTableNames) {
        Intrinsics.checkNotNullParameter(resolvedTableNames, "resolvedTableNames");
        return new a(this.invalidatedTables, resolvedTableNames);
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final C0811c getInvalidationTracker() {
        return this.invalidationTracker;
    }

    /* JADX INFO: renamed from: j */
    public final void m4885j() {
        try {
            InterfaceC0810b interfaceC0810b = this.invalidationService;
            if (interfaceC0810b != null) {
                this.clientId = interfaceC0810b.mo4837i1(this.invalidationCallback, this.name);
            }
        } catch (RemoteException e10) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4886k(@NotNull Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        if (this.stopped.compareAndSet(true, false)) {
            this.appContext.bindService(serviceIntent, this.serviceConnection, 1);
            this.invalidationTracker.m4855i(this.observer);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4887l() {
        if (this.stopped.compareAndSet(false, true)) {
            this.invalidationTracker.m4867w(this.observer);
            try {
                InterfaceC0810b interfaceC0810b = this.invalidationService;
                if (interfaceC0810b != null) {
                    interfaceC0810b.mo4838n2(this.invalidationCallback, this.clientId);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
            }
            this.appContext.unbindService(this.serviceConnection);
        }
    }
}
