package p006a5;

import android.database.SQLException;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.InterfaceC6009f;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p257kv.InterfaceC7383a;
import p582y4.InterfaceC13063f0;
import p582y4.InterfaceC13065g0;
import p612z4.C13659d;
import p634zt.C13927a;
import p634zt.C13933d;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7206i;
import p638kotlin.collections.C7229u;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a5.p */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u001b\u001c\u0019B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJJ\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2(\u0010\u0012\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u00000\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJH\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2(\u0010\u0012\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0096@¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010,\u001a\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010,R\u0014\u00108\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00107¨\u00069"}, m29992d2 = {"La5/p;", "Ly4/g0;", "La5/q;", "La5/b;", "connectionElementKey", "La5/j;", "delegate", BuildConfig.FLAVOR, "isReadOnly", "<init>", "(La5/b;La5/j;Z)V", "R", "Ly4/g0$a;", Payload.TYPE, "Lkotlin/Function2;", "Ly4/f0;", "Leu/b;", BuildConfig.FLAVOR, "block", "o", "(Ly4/g0$a;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "sql", "Lkotlin/Function1;", "Lg5/d;", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "c", "b", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "n", "()V", "i", "(Ly4/g0$a;Leu/b;)Ljava/lang/Object;", "success", "j", "(ZLeu/b;)Ljava/lang/Object;", "La5/b;", "k", "()La5/b;", "La5/j;", "l", "()La5/j;", "Z", "m", "()Z", "Lkotlin/collections/i;", "La5/p$c;", "d", "Lkotlin/collections/i;", "transactionStack", "e", "isRecycled", "Lg5/b;", "()Lg5/b;", "rawConnection", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0092p implements InterfaceC13065g0, InterfaceC0093q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0078b connectionElementKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0086j delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean isReadOnly;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C7206i<c> transactionStack;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile boolean isRecycled;

    /* JADX INFO: renamed from: a5.p$a */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010#R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {"La5/p$a;", "Lg5/d;", "delegate", "<init>", "(La5/p;Lg5/d;)V", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "C", "(I[B)V", BuildConfig.FLAVOR, "B", "(IJ)V", BuildConfig.FLAVOR, "m0", "(ILjava/lang/String;)V", "F", "(I)V", "getBlob", "(I)[B", "getLong", "(I)J", "I2", "(I)Ljava/lang/String;", BuildConfig.FLAVOR, "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "n3", "()Z", "reset", "()V", "H", "close", "a", "Lg5/d;", "b", "J", "threadId", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a implements InterfaceC5641d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC5641d delegate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long threadId;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0092p f280c;

        public a(@NotNull C0092p c0092p, InterfaceC5641d delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f280c = c0092p;
            this.delegate = delegate;
            this.threadId = C13659d.m52099b();
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: B */
        public void mo226B(int index, long value) {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                this.delegate.mo226B(index, value);
            } else {
                C5638a.m25524b(21, "Attempted to use statement on a different thread");
                throw new C13933d();
            }
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: C */
        public void mo227C(int index, @NotNull byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                this.delegate.mo227C(index, value);
            } else {
                C5638a.m25524b(21, "Attempted to use statement on a different thread");
                throw new C13933d();
            }
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: F */
        public void mo228F(int index) {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                this.delegate.mo228F(index);
            } else {
                C5638a.m25524b(21, "Attempted to use statement on a different thread");
                throw new C13933d();
            }
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: H */
        public void mo229H() {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                this.delegate.mo229H();
            } else {
                C5638a.m25524b(21, "Attempted to use statement on a different thread");
                throw new C13933d();
            }
        }

        @Override // p149g5.InterfaceC5641d
        @NotNull
        /* JADX INFO: renamed from: I2 */
        public String mo230I2(int index) {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                return this.delegate.mo230I2(index);
            }
            C5638a.m25524b(21, "Attempted to use statement on a different thread");
            throw new C13933d();
        }

        @Override // p149g5.InterfaceC5641d, java.lang.AutoCloseable
        public void close() {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                this.delegate.close();
            } else {
                C5638a.m25524b(21, "Attempted to use statement on a different thread");
                throw new C13933d();
            }
        }

        @Override // p149g5.InterfaceC5641d
        @NotNull
        public byte[] getBlob(int index) {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                return this.delegate.getBlob(index);
            }
            C5638a.m25524b(21, "Attempted to use statement on a different thread");
            throw new C13933d();
        }

        @Override // p149g5.InterfaceC5641d
        public int getColumnCount() {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                return this.delegate.getColumnCount();
            }
            C5638a.m25524b(21, "Attempted to use statement on a different thread");
            throw new C13933d();
        }

        @Override // p149g5.InterfaceC5641d
        @NotNull
        public String getColumnName(int index) {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                return this.delegate.getColumnName(index);
            }
            C5638a.m25524b(21, "Attempted to use statement on a different thread");
            throw new C13933d();
        }

        @Override // p149g5.InterfaceC5641d
        public long getLong(int index) {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                return this.delegate.getLong(index);
            }
            C5638a.m25524b(21, "Attempted to use statement on a different thread");
            throw new C13933d();
        }

        @Override // p149g5.InterfaceC5641d
        public boolean isNull(int index) {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                return this.delegate.isNull(index);
            }
            C5638a.m25524b(21, "Attempted to use statement on a different thread");
            throw new C13933d();
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: m0 */
        public void mo232m0(int index, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                this.delegate.mo232m0(index, value);
            } else {
                C5638a.m25524b(21, "Attempted to use statement on a different thread");
                throw new C13933d();
            }
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: n3 */
        public boolean mo233n3() {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                return this.delegate.mo233n3();
            }
            C5638a.m25524b(21, "Attempted to use statement on a different thread");
            throw new C13933d();
        }

        @Override // p149g5.InterfaceC5641d
        public void reset() {
            if (this.f280c.isRecycled) {
                C5638a.m25524b(21, "Statement is recycled");
                throw new C13933d();
            }
            if (this.threadId == C13659d.m52099b()) {
                this.delegate.reset();
            } else {
                C5638a.m25524b(21, "Attempted to use statement on a different thread");
                throw new C13933d();
            }
        }
    }

    /* JADX INFO: renamed from: a5.p$b */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"La5/p$b;", "T", "Ly4/f0;", "La5/q;", "<init>", "(La5/p;)V", "R", BuildConfig.FLAVOR, "sql", "Lkotlin/Function1;", "Lg5/d;", "block", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lg5/b;", "d", "()Lg5/b;", "rawConnection", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class b<T> implements InterfaceC13063f0<T>, InterfaceC0093q {
        public b() {
        }

        @Override // p582y4.InterfaceC13076m
        @Nullable
        /* JADX INFO: renamed from: a */
        public <R> Object mo240a(@NotNull String str, @NotNull Function1<? super InterfaceC5641d, ? extends R> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
            return C0092p.this.mo240a(str, function1, interfaceC4681b);
        }

        @Override // p006a5.InterfaceC0093q
        @NotNull
        /* JADX INFO: renamed from: d */
        public InterfaceC5639b getDelegate() {
            return C0092p.this.getDelegate();
        }
    }

    /* JADX INFO: renamed from: a5.p$c */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"La5/p$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "shouldRollback", "<init>", "(IZ)V", "a", "I", "()I", "b", "Z", "()Z", "setShouldRollback", "(Z)V", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean shouldRollback;

        public c(int i10, boolean z10) {
            this.id = i10;
            this.shouldRollback = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShouldRollback() {
            return this.shouldRollback;
        }
    }

    /* JADX INFO: renamed from: a5.p$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f284a;

        static {
            int[] iArr = new int[InterfaceC13065g0.a.values().length];
            try {
                iArr[InterfaceC13065g0.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC13065g0.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC13065g0.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f284a = iArr;
        }
    }

    /* JADX INFO: renamed from: a5.p$e */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PooledConnectionImpl", m26366f = "ConnectionPoolImpl.kt", m26367l = {629}, m26368m = "beginTransaction")
    public static final class e extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f285t;

        /* JADX INFO: renamed from: u */
        public Object f286u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f287v;

        /* JADX INFO: renamed from: x */
        public int f289x;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f287v = obj;
            this.f289x |= Integer.MIN_VALUE;
            return C0092p.this.m262i(null, this);
        }
    }

    /* JADX INFO: renamed from: a5.p$f */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PooledConnectionImpl", m26366f = "ConnectionPoolImpl.kt", m26367l = {629}, m26368m = "endTransaction")
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public boolean f290t;

        /* JADX INFO: renamed from: u */
        public Object f291u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f292v;

        /* JADX INFO: renamed from: x */
        public int f294x;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f292v = obj;
            this.f294x |= Integer.MIN_VALUE;
            return C0092p.this.m263j(false, this);
        }
    }

    /* JADX INFO: renamed from: a5.p$g */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PooledConnectionImpl", m26366f = "ConnectionPoolImpl.kt", m26367l = {464, 468, 482, 482, 482}, m26368m = "transaction")
    public static final class g<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f295t;

        /* JADX INFO: renamed from: u */
        public Object f296u;

        /* JADX INFO: renamed from: v */
        public int f297v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f298w;

        /* JADX INFO: renamed from: y */
        public int f300y;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f298w = obj;
            this.f300y |= Integer.MIN_VALUE;
            return C0092p.this.m261o(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a5.p$h */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.PooledConnectionImpl", m26366f = "ConnectionPoolImpl.kt", m26367l = {640}, m26368m = "usePrepared")
    public static final class h<R> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f301t;

        /* JADX INFO: renamed from: u */
        public Object f302u;

        /* JADX INFO: renamed from: v */
        public Object f303v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f304w;

        /* JADX INFO: renamed from: y */
        public int f306y;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f304w = obj;
            this.f306y |= Integer.MIN_VALUE;
            return C0092p.this.mo240a(null, null, this);
        }
    }

    public C0092p(@NotNull C0078b connectionElementKey, @NotNull C0086j delegate, boolean z10) {
        Intrinsics.checkNotNullParameter(connectionElementKey, "connectionElementKey");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.connectionElementKey = connectionElementKey;
        this.delegate = delegate;
        this.isReadOnly = z10;
        this.transactionStack = new C7206i<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bc, code lost:
    
        if (m263j(false, r0) == r1) goto L60;
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <R> Object m261o(InterfaceC13065g0.a aVar, Function2<? super InterfaceC13063f0<R>, ? super InterfaceC4681b<? super R>, ? extends Object> function2, InterfaceC4681b<? super R> interfaceC4681b) throws Throwable {
        g gVar;
        Throwable th2;
        int i10;
        boolean z10;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i11 = gVar.f300y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                gVar.f300y = i11 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        Object objInvoke = gVar.f298w;
        Object objM24843e = C5447c.m24843e();
        int i12 = gVar.f300y;
        InterfaceC0079c.a aVar2 = null;
        try {
            if (i12 == 0) {
                C13947o.m52701b(objInvoke);
                if (aVar == null) {
                    aVar = InterfaceC13065g0.a.DEFERRED;
                }
                gVar.f295t = function2;
                gVar.f300y = 1;
                if (m262i(aVar, gVar) != objM24843e) {
                }
                return objM24843e;
            }
            if (i12 == 1) {
                function2 = (Function2) gVar.f295t;
                C13947o.m52701b(objInvoke);
            } else {
                if (i12 != 2) {
                    if (i12 == 3 || i12 == 4) {
                        Object obj = gVar.f295t;
                        C13947o.m52701b(objInvoke);
                        return obj;
                    }
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) gVar.f296u;
                    th2 = (Throwable) gVar.f295t;
                    try {
                        C13947o.m52701b(objInvoke);
                    } catch (SQLException e10) {
                        e = e10;
                        if (th2 != null) {
                            throw e;
                        }
                        C13927a.m52660a(th2, e);
                    }
                    throw th;
                }
                i10 = gVar.f297v;
                C13947o.m52701b(objInvoke);
            }
            z10 = i10 != 0;
            gVar.f295t = objInvoke;
            gVar.f300y = 3;
            if (m263j(z10, gVar) != objM24843e) {
                return objM24843e;
            }
            return objInvoke;
            b bVar = new b();
            gVar.f295t = null;
            gVar.f297v = 1;
            gVar.f300y = 2;
            objInvoke = function2.invoke(bVar, gVar);
            if (objInvoke != objM24843e) {
                i10 = 1;
                if (i10 != 0) {
                }
                gVar.f295t = objInvoke;
                gVar.f300y = 3;
                if (m263j(z10, gVar) != objM24843e) {
                    return objInvoke;
                }
            }
        } catch (Throwable th3) {
            try {
                try {
                    if (th3 instanceof InterfaceC0079c.a) {
                        Object objM204a = th3.m204a();
                        gVar.f295t = objM204a;
                        gVar.f300y = 4;
                        if (m263j(false, gVar) == objM24843e) {
                            return objM24843e;
                        }
                        return objM204a;
                    }
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        aVar2 = th3;
                        th = th4;
                        gVar.f295t = aVar2;
                        gVar.f296u = th;
                        gVar.f300y = 5;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                gVar.f295t = aVar2;
                gVar.f296u = th;
                gVar.f300y = 5;
            } catch (SQLException e11) {
                e = e11;
                th2 = aVar2;
                if (th2 != null) {
                    throw e;
                }
                C13927a.m52660a(th2, e);
            }
        }
        return objM24843e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p582y4.InterfaceC13076m
    @Nullable
    /* JADX INFO: renamed from: a */
    public <R> Object mo240a(@NotNull String str, @NotNull Function1<? super InterfaceC5641d, ? extends R> function1, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        h hVar;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof h) {
            hVar = (h) interfaceC4681b;
            int i10 = hVar.f306y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f306y = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC4681b);
            }
        } else {
            hVar = new h(interfaceC4681b);
        }
        Object obj = hVar.f304w;
        Object objM24843e = C5447c.m24843e();
        int i11 = hVar.f306y;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            if (this.isRecycled) {
                C5638a.m25524b(21, "Connection is recycled");
                throw new C13933d();
            }
            C0077a c0077a = (C0077a) hVar.getContext().get(getConnectionElementKey());
            if (c0077a == null || c0077a.getConnectionWrapper() != this) {
                C5638a.m25524b(21, "Attempted to use connection on a different coroutine");
                throw new C13933d();
            }
            interfaceC7383a = this.delegate;
            hVar.f301t = str;
            hVar.f302u = function1;
            hVar.f303v = interfaceC7383a;
            hVar.f306y = 1;
            if (interfaceC7383a.mo221d(null, hVar) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC7383a interfaceC7383a2 = (InterfaceC7383a) hVar.f303v;
            function1 = (Function1) hVar.f302u;
            String str2 = (String) hVar.f301t;
            C13947o.m52701b(obj);
            interfaceC7383a = interfaceC7383a2;
            str = str2;
        }
        try {
            a aVar = new a(this, this.delegate.mo225w3(str));
            try {
                R rInvoke = function1.invoke(aVar);
                C9042a.m36932a(aVar, null);
                interfaceC7383a.mo223f(null);
                return rInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(aVar, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            interfaceC7383a.mo223f(null);
            throw th4;
        }
    }

    @Override // p582y4.InterfaceC13065g0
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo241b(@NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        if (this.isRecycled) {
            C5638a.m25524b(21, "Connection is recycled");
            throw new C13933d();
        }
        C0077a c0077a = (C0077a) interfaceC4681b.getContext().get(getConnectionElementKey());
        if (c0077a != null && c0077a.getConnectionWrapper() == this) {
            return C6005b.m26361a(!this.transactionStack.isEmpty() || this.delegate.mo218G());
        }
        C5638a.m25524b(21, "Attempted to use connection on a different coroutine");
        throw new C13933d();
    }

    @Override // p582y4.InterfaceC13065g0
    @Nullable
    /* JADX INFO: renamed from: c */
    public <R> Object mo242c(@NotNull InterfaceC13065g0.a aVar, @NotNull Function2<? super InterfaceC13063f0<R>, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        if (this.isRecycled) {
            C5638a.m25524b(21, "Connection is recycled");
            throw new C13933d();
        }
        C0077a c0077a = (C0077a) interfaceC4681b.getContext().get(getConnectionElementKey());
        if (c0077a != null && c0077a.getConnectionWrapper() == this) {
            return m261o(aVar, function2, interfaceC4681b);
        }
        C5638a.m25524b(21, "Attempted to use connection on a different coroutine");
        throw new C13933d();
    }

    @Override // p006a5.InterfaceC0093q
    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC5639b getDelegate() {
        return this.delegate;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m262i(InterfaceC13065g0.a aVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
        e eVar;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof e) {
            eVar = (e) interfaceC4681b;
            int i10 = eVar.f289x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f289x = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC4681b);
            }
        } else {
            eVar = new e(interfaceC4681b);
        }
        Object obj = eVar.f287v;
        Object objM24843e = C5447c.m24843e();
        int i11 = eVar.f289x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            interfaceC7383a = this.delegate;
            eVar.f285t = aVar;
            eVar.f286u = interfaceC7383a;
            eVar.f289x = 1;
            if (interfaceC7383a.mo221d(null, eVar) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC7383a interfaceC7383a2 = (InterfaceC7383a) eVar.f286u;
            InterfaceC13065g0.a aVar2 = (InterfaceC13065g0.a) eVar.f285t;
            C13947o.m52701b(obj);
            interfaceC7383a = interfaceC7383a2;
            aVar = aVar2;
        }
        try {
            int size = this.transactionStack.size();
            if (this.transactionStack.isEmpty()) {
                int i12 = d.f284a[aVar.ordinal()];
                if (i12 == 1) {
                    C5638a.m25523a(this.delegate, "BEGIN DEFERRED TRANSACTION");
                } else if (i12 == 2) {
                    C5638a.m25523a(this.delegate, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i12 != 3) {
                        throw new C13944l();
                    }
                    C5638a.m25523a(this.delegate, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                C5638a.m25523a(this.delegate, "SAVEPOINT '" + size + '\'');
            }
            this.transactionStack.addLast(new c(size, false));
            Unit unit = Unit.f28062a;
            interfaceC7383a.mo223f(null);
            return unit;
        } catch (Throwable th2) {
            interfaceC7383a.mo223f(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m263j(boolean z10, InterfaceC4681b<? super Unit> interfaceC4681b) {
        f fVar;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i10 = fVar.f294x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f294x = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        Object obj = fVar.f292v;
        Object objM24843e = C5447c.m24843e();
        int i11 = fVar.f294x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C0086j c0086j = this.delegate;
            fVar.f291u = c0086j;
            fVar.f290t = z10;
            fVar.f294x = 1;
            if (c0086j.mo221d(null, fVar) == objM24843e) {
                return objM24843e;
            }
            interfaceC7383a = c0086j;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = fVar.f290t;
            interfaceC7383a = (InterfaceC7383a) fVar.f291u;
            C13947o.m52701b(obj);
        }
        try {
            if (this.transactionStack.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar = (c) C7229u.m30250H(this.transactionStack);
            if (!z10 || cVar.getShouldRollback()) {
                if (this.transactionStack.isEmpty()) {
                    C5638a.m25523a(this.delegate, "ROLLBACK TRANSACTION");
                } else {
                    C5638a.m25523a(this.delegate, "ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar.getId() + '\'');
                }
            } else if (this.transactionStack.isEmpty()) {
                C5638a.m25523a(this.delegate, "END TRANSACTION");
            } else {
                C5638a.m25523a(this.delegate, "RELEASE SAVEPOINT '" + cVar.getId() + '\'');
            }
            Unit unit = Unit.f28062a;
            interfaceC7383a.mo223f(null);
            return unit;
        } catch (Throwable th2) {
            interfaceC7383a.mo223f(null);
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final C0078b getConnectionElementKey() {
        return this.connectionElementKey;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final C0086j getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: n */
    public final void m267n() {
        if (this.isRecycled) {
            return;
        }
        this.isRecycled = true;
        if (this.delegate.mo218G()) {
            C5638a.m25523a(this.delegate, "ROLLBACK TRANSACTION");
        }
    }
}
