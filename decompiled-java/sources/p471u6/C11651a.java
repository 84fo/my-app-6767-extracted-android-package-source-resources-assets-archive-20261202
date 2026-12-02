package p471u6;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p499v6.C11992e;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: u6.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lu6/a;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/g;", Payload.SOURCE, "Lu6/q;", "a", "(Lew/g;)Lu6/q;", Payload.RESPONSE, "Lew/f;", "sink", BuildConfig.FLAVOR, "b", "(Lu6/q;Lew/f;)V", "coil-network-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11651a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11651a f42695a = new C11651a();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final NetworkResponse m45157a(@NotNull InterfaceC4726g source) {
        int i10 = Integer.parseInt(source.mo22388b1());
        long j10 = Long.parseLong(source.mo22388b1());
        long j11 = Long.parseLong(source.mo22388b1());
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        int i11 = Integer.parseInt(source.mo22388b1());
        for (int i12 = 0; i12 < i11; i12++) {
            C11992e.m46519b(aVar, source.mo22388b1());
        }
        return new NetworkResponse(i10, j10, j11, aVar.m45205b(), null, null, 48, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m45158b(@NotNull NetworkResponse response, @NotNull InterfaceC4724f sink) {
        sink.mo22360A1(response.getCode()).writeByte(10);
        sink.mo22360A1(response.getRequestMillis()).writeByte(10);
        sink.mo22360A1(response.getResponseMillis()).writeByte(10);
        Set<Map.Entry<String, List<String>>> setEntrySet = response.getHeaders().m45201b().entrySet();
        Iterator<T> it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        sink.mo22360A1(size).writeByte(10);
        for (Map.Entry<String, List<String>> entry : setEntrySet) {
            Iterator<String> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                sink.mo22363D0(entry.getKey()).mo22363D0(":").mo22363D0(it2.next()).writeByte(10);
            }
        }
    }
}
