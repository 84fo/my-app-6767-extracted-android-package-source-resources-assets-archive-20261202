package p329o9;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p242k9.C7044e;
import p268l9.AbstractC7487h;
import p268l9.C7480a;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;

/* JADX INFO: renamed from: o9.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9147i<T extends IInterface> extends AbstractC9132d<T> implements C7480a.f {

    /* JADX INFO: renamed from: b */
    public final C9138f f34881b;

    /* JADX INFO: renamed from: c */
    public final Set f34882c;

    /* JADX INFO: renamed from: d */
    public final Account f34883d;

    @Deprecated
    public AbstractC9147i(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull C9138f c9138f, @NonNull AbstractC7487h.a aVar, @NonNull AbstractC7487h.b bVar) {
        this(context, looper, i10, c9138f, (InterfaceC7918e) aVar, (InterfaceC7945n) bVar);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Set<Scope> mo26741c() {
        return requiresSignIn() ? this.f34882c : Collections.EMPTY_SET;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final C9138f m37445d() {
        return this.f34881b;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public Set<Scope> m37446e(@NonNull Set<Scope> set) {
        return set;
    }

    /* JADX INFO: renamed from: f */
    public final Set m37447f(@NonNull Set set) {
        Set<Scope> setM37446e = m37446e(set);
        Iterator<Scope> it = setM37446e.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setM37446e;
    }

    @Override // p329o9.AbstractC9132d
    public final Account getAccount() {
        return this.f34883d;
    }

    @Override // p329o9.AbstractC9132d
    public Executor getBindServiceExecutor() {
        return null;
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final Set<Scope> getScopes() {
        return this.f34882c;
    }

    public AbstractC9147i(@NonNull Context context, @NonNull Looper looper, int i10, @NonNull C9138f c9138f, @NonNull InterfaceC7918e interfaceC7918e, @NonNull InterfaceC7945n interfaceC7945n) {
        this(context, looper, AbstractC9150j.m37452a(context), C7044e.m29535o(), i10, c9138f, (InterfaceC7918e) C9177s.m37507l(interfaceC7918e), (InterfaceC7945n) C9177s.m37507l(interfaceC7945n));
    }

    public AbstractC9147i(@NonNull Context context, @NonNull Looper looper, @NonNull AbstractC9150j abstractC9150j, @NonNull C7044e c7044e, int i10, @NonNull C9138f c9138f, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        super(context, looper, abstractC9150j, c7044e, i10, interfaceC7918e == null ? null : new C9151j0(interfaceC7918e), interfaceC7945n != null ? new C9154k0(interfaceC7945n) : null, c9138f.m37415l());
        this.f34881b = c9138f;
        this.f34883d = c9138f.m37404a();
        this.f34882c = m37447f(c9138f.m37407d());
    }
}
