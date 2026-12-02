package p499v6;

import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p471u6.InterfaceC11652b;
import p471u6.NetworkRequest;
import p471u6.NetworkResponse;
import p584y6.Options;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: v6.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lv6/a;", "Lu6/b;", "<init>", "()V", "Lu6/q;", "cacheResponse", "Lu6/o;", "networkRequest", "Ly6/p;", "options", "Lu6/b$b;", "a", "(Lu6/q;Lu6/o;Ly6/p;Leu/b;)Ljava/lang/Object;", "networkResponse", "Lu6/b$c;", "b", "(Lu6/q;Lu6/o;Lu6/q;Ly6/p;Leu/b;)Ljava/lang/Object;", "coil-network-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11988a implements InterfaceC11652b {
    @Override // p471u6.InterfaceC11652b
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45159a(@NotNull NetworkResponse networkResponse, @NotNull NetworkRequest networkRequest, @NotNull Options options, @NotNull InterfaceC4681b<? super InterfaceC11652b.ReadResult> interfaceC4681b) {
        return new InterfaceC11652b.ReadResult(networkResponse);
    }

    @Override // p471u6.InterfaceC11652b
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo45160b(@Nullable NetworkResponse networkResponse, @NotNull NetworkRequest networkRequest, @NotNull NetworkResponse networkResponse2, @NotNull Options options, @NotNull InterfaceC4681b<? super InterfaceC11652b.WriteResult> interfaceC4681b) {
        return (networkResponse2.getCode() != 304 || networkResponse == null) ? new InterfaceC11652b.WriteResult(networkResponse2) : new InterfaceC11652b.WriteResult(NetworkResponse.m45213b(networkResponse2, 0, 0L, 0L, C11992e.m46521d(networkResponse.getHeaders(), networkResponse2.getHeaders()), null, null, 39, null));
    }
}
