package p478uh;

import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteFullException;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p340ok.C9721q;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: uh.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aH\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a6\u0010\r\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@¢\u0006\u0004\b\r\u0010\t\u001a6\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@¢\u0006\u0004\b\u000f\u0010\t¨\u0006\u0010"}, m29992d2 = {"T", BuildConfig.FLAVOR, "tag", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "getFunc", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "insertFunc", BuildConfig.FLAVOR, "b", "func", "c", "database_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11696h {

    /* JADX INFO: renamed from: uh.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.DaoExtensionsKt", m26366f = "DaoExtensions.kt", m26367l = {9}, m26368m = "safeGetList", m26369v = 1)
    public static final class a<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42853t;

        /* JADX INFO: renamed from: u */
        public Object f42854u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42855v;

        /* JADX INFO: renamed from: w */
        public int f42856w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42855v = obj;
            this.f42856w |= Integer.MIN_VALUE;
            return C11696h.m45329a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: uh.h$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.DaoExtensionsKt", m26366f = "DaoExtensions.kt", m26367l = {23}, m26368m = "safeInsert", m26369v = 1)
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42857t;

        /* JADX INFO: renamed from: u */
        public Object f42858u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42859v;

        /* JADX INFO: renamed from: w */
        public int f42860w;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42859v = obj;
            this.f42860w |= Integer.MIN_VALUE;
            return C11696h.m45330b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: uh.h$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.db.dao.DaoExtensionsKt", m26366f = "DaoExtensions.kt", m26367l = {RequestError.NETWORK_FAILURE}, m26368m = "safeSqlInvoke", m26369v = 1)
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42861t;

        /* JADX INFO: renamed from: u */
        public Object f42862u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42863v;

        /* JADX INFO: renamed from: w */
        public int f42864w;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42863v = obj;
            this.f42864w |= Integer.MIN_VALUE;
            return C11696h.m45331c(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T> Object m45329a(@NotNull String str, @NotNull Function1<? super InterfaceC4681b<? super List<? extends T>>, ? extends Object> function1, @NotNull InterfaceC4681b<? super List<? extends T>> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f42856w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42856w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f42855v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f42856w;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            aVar.f42853t = str;
            aVar.f42854u = C6015l.m26378a(function1);
            aVar.f42856w = 1;
            Object objInvoke = function1.invoke(aVar);
            return objInvoke == objM24843e ? objM24843e : objInvoke;
        } catch (SQLiteDiskIOException e10) {
            C9721q.m38946f(str, "Ran into IOException. Failed to get.", e10);
            return C7220p.m30215k();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Boolean, java.lang.Object] */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m45330b(@NotNull String str, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function1, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f42860w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f42860w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object obj = bVar.f42859v;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f42860w;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                bVar.f42857t = str;
                bVar.f42858u = C6015l.m26378a(function1);
                bVar.f42860w = 1;
                if (function1.invoke(bVar) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            str = C6005b.m26361a(true);
            return str;
        } catch (SQLiteDiskIOException e10) {
            C9721q.m38946f(str, "Ran into IOException. Failed to insert", e10);
            return C6005b.m26361a(false);
        } catch (SQLiteFullException e11) {
            C9721q.m38946f(str, "Database is full. Failed to insert.", e11);
            return C6005b.m26361a(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* JADX INFO: renamed from: c */
    public static final Object m45331c(@NotNull String str, @NotNull Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function1, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        c cVar;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f42864w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f42864w = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object obj = cVar.f42863v;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f42864w;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                cVar.f42861t = str;
                cVar.f42862u = C6015l.m26378a(function1);
                cVar.f42864w = 1;
                Object objInvoke = function1.invoke(cVar);
                str = objInvoke;
                if (objInvoke == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) cVar.f42861t;
                C13947o.m52701b(obj);
                str = str2;
            }
        } catch (SQLiteFullException e10) {
            C9721q.m38946f(str, "Failed to invoke SQL in database.", e10);
        }
        return Unit.f28062a;
    }
}
