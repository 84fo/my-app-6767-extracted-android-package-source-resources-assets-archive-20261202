package lt;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p111eo.AbstractC4377s;

/* JADX INFO: renamed from: lt.l */
/* JADX INFO: loaded from: classes3.dex */
public class C7701l implements InterfaceC7700k {

    /* JADX INFO: renamed from: a */
    public final Map<Class<? extends AbstractC4377s>, InterfaceC7709t> f29326a;

    /* JADX INFO: renamed from: lt.l$a */
    public static class a implements InterfaceC7700k.a {

        /* JADX INFO: renamed from: a */
        public final Map<Class<? extends AbstractC4377s>, InterfaceC7709t> f29327a = new HashMap(3);

        @Override // lt.InterfaceC7700k.a
        @NonNull
        /* JADX INFO: renamed from: a */
        public <N extends AbstractC4377s> InterfaceC7700k.a mo31807a(@NonNull Class<N> cls, InterfaceC7709t interfaceC7709t) {
            if (interfaceC7709t == null) {
                this.f29327a.remove(cls);
                return this;
            }
            this.f29327a.put(cls, interfaceC7709t);
            return this;
        }

        @Override // lt.InterfaceC7700k.a
        @NonNull
        public InterfaceC7700k build() {
            return new C7701l(Collections.unmodifiableMap(this.f29327a));
        }
    }

    public C7701l(@NonNull Map<Class<? extends AbstractC4377s>, InterfaceC7709t> map) {
        this.f29326a = map;
    }

    @Override // lt.InterfaceC7700k
    /* JADX INFO: renamed from: a */
    public <N extends AbstractC4377s> InterfaceC7709t mo31806a(@NonNull Class<N> cls) {
        return this.f29326a.get(cls);
    }
}
