package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.C0811c;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p006a5.C0094r;
import p019av.InterfaceC1021p0;
import p041c5.C1466b;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p149g5.InterfaceC5639b;
import p582y4.AbstractC13084u;
import p582y4.C13064g;
import p582y4.C13075l0;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.room.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 #2\u00020\u0001:\u0002?;BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\rH\u0080@¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0001¢\u0006\u0004\b'\u0010\u000fJ\r\u0010(\u001a\u00020\r¢\u0006\u0004\b(\u0010\u000fJ9\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070+2\u0012\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u0012H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u0010\u000fJ\u001d\u00102\u001a\u00020\r2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0000¢\u0006\u0004\b2\u0010\u001cJ'\u00108\u001a\u00020\r2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u00052\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\rH\u0000¢\u0006\u0004\b:\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\"\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020K0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010@R\u0018\u0010R\u001a\u00060Nj\u0002`O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\r0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010UR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\r0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010UR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010^R\u0014\u0010a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010`¨\u0006b"}, m29992d2 = {"Landroidx/room/c;", BuildConfig.FLAVOR, "Ly4/u;", "database", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "shadowTablesMap", BuildConfig.FLAVOR, "viewTables", BuildConfig.FLAVOR, "tableNames", "<init>", "(Ly4/u;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", BuildConfig.FLAVOR, "r", "()V", "Landroidx/room/c$b;", "observer", BuildConfig.FLAVOR, "h", "(Landroidx/room/c$b;)Z", "x", BuildConfig.FLAVOR, "k", "()Ljava/util/List;", BuildConfig.FLAVOR, "tableIds", "p", "(Ljava/util/Set;)V", "Lc5/b;", "autoCloser", "y", "(Lc5/b;)V", "Lg5/b;", "connection", "o", "(Lg5/b;)V", "A", "(Leu/b;)Ljava/lang/Object;", "B", "u", "tables", "emitInitialState", "Ldv/h;", "j", "([Ljava/lang/String;Z)Ldv/h;", "i", "(Landroidx/room/c$b;)V", "w", "v", "q", "Landroid/content/Context;", "context", "name", "Landroid/content/Intent;", "serviceIntent", "n", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "z", "a", "Ly4/u;", "l", "()Ly4/u;", "b", "Ljava/util/Map;", "c", "d", "[Ljava/lang/String;", "m", "()[Ljava/lang/String;", "Ly4/l0;", "e", "Ly4/l0;", "implementation", BuildConfig.FLAVOR, "Landroidx/room/e;", "f", "observerMap", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "g", "Ljava/util/concurrent/locks/ReentrantLock;", "observerMapLock", "Lc5/b;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "onRefreshScheduled", "onRefreshCompleted", "Ly4/g;", "Ly4/g;", "invalidationLiveDataContainer", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "Landroidx/room/d;", "Landroidx/room/d;", "multiInstanceInvalidationClient", "Ljava/lang/Object;", "trackerLock", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C0811c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> shadowTablesMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Set<String>> viewTables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String[] tableNames;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C13075l0 implementation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<b, C0813e> observerMap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ReentrantLock observerMapLock;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public C1466b autoCloser;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onRefreshScheduled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onRefreshCompleted;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C13064g invalidationLiveDataContainer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Intent multiInstanceInvalidationIntent;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public C0812d multiInstanceInvalidationClient;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Object trackerLock;

    /* JADX INFO: renamed from: androidx.room.c$b */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"Landroidx/room/c$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tables", "<init>", "([Ljava/lang/String;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "c", "(Ljava/util/Set;)V", "a", "[Ljava/lang/String;", "()[Ljava/lang/String;", BuildConfig.FLAVOR, "b", "()Z", "isRemote", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String[] tables;

        public b(@NotNull String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            this.tables = tables;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String[] getTables() {
            return this.tables;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo4872b() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo4873c(@NotNull Set<String> tables);
    }

    /* JADX INFO: renamed from: androidx.room.c$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class c extends C7265k implements Function1<Set<? extends Integer>, Unit> {
        public c(Object obj) {
            super(1, obj, C0811c.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m4874d(Set<Integer> p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            ((C0811c) this.receiver).m4862p(p8);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Integer> set) {
            m4874d(set);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.InvalidationTracker$removeObserver$1", m26366f = "InvalidationTracker.android.kt", m26367l = {310}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f3715t;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C0811c.this.new d(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f3715t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C13075l0 c13075l0 = C0811c.this.implementation;
                this.f3715t = 1;
                if (c13075l0.m49960x(this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$e */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class e extends C7265k implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, C0811c.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m4875d() {
            ((C0811c) this.receiver).m4864r();
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m4875d();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.InvalidationTracker$syncBlocking$1", m26366f = "InvalidationTracker.android.kt", m26367l = {152}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f3717t;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C0811c.this.new f(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f3717t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C0811c c0811c = C0811c.this;
                this.f3717t = 1;
                if (c0811c.m4852A(this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    public C0811c(@NotNull AbstractC13084u database, @NotNull Map<String, String> shadowTablesMap, @NotNull Map<String, Set<String>> viewTables, @NotNull String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.tableNames = tableNames;
        C13075l0 c13075l0 = new C13075l0(database, shadowTablesMap, viewTables, tableNames, database.getUseTempTrackingTable(), new c(this));
        this.implementation = c13075l0;
        this.observerMap = new LinkedHashMap();
        this.observerMapLock = new ReentrantLock();
        this.onRefreshScheduled = new Function0() { // from class: y4.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0811c.m4851t(this.f47857a);
            }
        };
        this.onRefreshCompleted = new Function0() { // from class: y4.i
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0811c.m4850s(this.f47858a);
            }
        };
        this.invalidationLiveDataContainer = new C13064g(database);
        this.trackerLock = new Object();
        c13075l0.m49957u(new Function0() { // from class: y4.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0811c.m4846d(this.f47859a));
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m4846d(C0811c c0811c) {
        return !c0811c.database.m49996F() || c0811c.database.m50003M();
    }

    /* JADX INFO: renamed from: s */
    public static final Unit m4850s(C0811c c0811c) {
        C1466b c1466b = c0811c.autoCloser;
        if (c1466b != null) {
            c1466b.m8055g();
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t */
    public static final Unit m4851t(C0811c c0811c) {
        C1466b c1466b = c0811c.autoCloser;
        if (c1466b != null) {
            c1466b.m8058j();
        }
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: A */
    public final Object m4852A(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        Object objM49960x = this.implementation.m49960x(interfaceC4681b);
        return objM49960x == C5447c.m24843e() ? objM49960x : Unit.f28062a;
    }

    /* JADX INFO: renamed from: B */
    public final void m4853B() {
        C0094r.m270a(new f(null));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4854h(b observer) {
        Pair<String[], int[]> pairM49961y = this.implementation.m49961y(observer.getTables());
        String[] strArrM29998a = pairM49961y.m29998a();
        int[] iArrM29999b = pairM49961y.m29999b();
        C0813e c0813e = new C0813e(observer, iArrM29999b, strArrM29998a);
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            C0813e c0813ePut = this.observerMap.containsKey(observer) ? (C0813e) C7211k0.m30118k(this.observerMap, observer) : this.observerMap.put(observer, c0813e);
            reentrantLock.unlock();
            return c0813ePut == null && this.implementation.m49952p(iArrM29999b);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4855i(@NotNull b observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!observer.mo4872b()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        m4854h(observer);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final InterfaceC3920h<Set<String>> m4856j(@NotNull String[] tables, boolean emitInitialState) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        Pair<String[], int[]> pairM49961y = this.implementation.m49961y(tables);
        String[] strArrM29998a = pairM49961y.m29998a();
        InterfaceC3920h<Set<String>> interfaceC3920hM49950m = this.implementation.m49950m(strArrM29998a, pairM49961y.m29999b(), emitInitialState);
        C0812d c0812d = this.multiInstanceInvalidationClient;
        InterfaceC3920h<Set<String>> interfaceC3920hM4883h = c0812d != null ? c0812d.m4883h(strArrM29998a) : null;
        return interfaceC3920hM4883h != null ? C3924j.m19981C(interfaceC3920hM49950m, interfaceC3920hM4883h) : interfaceC3920hM49950m;
    }

    /* JADX INFO: renamed from: k */
    public final List<b> m4857k() {
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            return CollectionsKt.m30014M0(this.observerMap.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final AbstractC13084u getDatabase() {
        return this.database;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String[] getTableNames() {
        return this.tableNames;
    }

    /* JADX INFO: renamed from: n */
    public final void m4860n(@NotNull Context context, @NotNull String name, @NotNull Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        this.multiInstanceInvalidationIntent = serviceIntent;
        this.multiInstanceInvalidationClient = new C0812d(context, name, this);
    }

    /* JADX INFO: renamed from: o */
    public final void m4861o(@NotNull InterfaceC5639b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.implementation.m49949l(connection);
        synchronized (this.trackerLock) {
            try {
                C0812d c0812d = this.multiInstanceInvalidationClient;
                if (c0812d != null) {
                    Intent intent = this.multiInstanceInvalidationIntent;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    c0812d.m4886k(intent);
                    Unit unit = Unit.f28062a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4862p(Set<Integer> tableIds) {
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            List listM0 = CollectionsKt.m30014M0(this.observerMap.values());
            reentrantLock.unlock();
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                ((C0813e) it.next()).m4890c(tableIds);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m4863q(@NotNull Set<String> tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            List<C0813e> listM0 = CollectionsKt.m30014M0(this.observerMap.values());
            reentrantLock.unlock();
            for (C0813e c0813e : listM0) {
                if (!c0813e.getObserver().mo4872b()) {
                    c0813e.m4891d(tables);
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m4864r() {
        synchronized (this.trackerLock) {
            try {
                C0812d c0812d = this.multiInstanceInvalidationClient;
                if (c0812d != null) {
                    List<b> listM4857k = m4857k();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM4857k) {
                        if (!((b) obj).mo4872b()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        c0812d.m4887l();
                    }
                }
                this.implementation.m49955s();
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m4865u() {
        this.implementation.m49954r(this.onRefreshScheduled, this.onRefreshCompleted);
    }

    /* JADX INFO: renamed from: v */
    public void m4866v() {
        this.implementation.m49954r(this.onRefreshScheduled, this.onRefreshCompleted);
    }

    /* JADX INFO: renamed from: w */
    public void m4867w(@NotNull b observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (m4868x(observer)) {
            C0094r.m270a(new d(null));
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m4868x(b observer) {
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            C0813e c0813eRemove = this.observerMap.remove(observer);
            reentrantLock.unlock();
            return c0813eRemove != null && this.implementation.m49953q(c0813eRemove.getTableIds());
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m4869y(@NotNull C1466b autoCloser) {
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.autoCloser = autoCloser;
        autoCloser.m8062n(new e(this));
    }

    /* JADX INFO: renamed from: z */
    public final void m4870z() {
        C0812d c0812d = this.multiInstanceInvalidationClient;
        if (c0812d != null) {
            c0812d.m4887l();
        }
    }
}
