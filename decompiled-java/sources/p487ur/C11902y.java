package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaTextView;
import p346or.C9771g;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C11902y implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final PersonaTextView f43635a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final PersonaTextView f43636b;

    public C11902y(@NonNull PersonaTextView personaTextView, @NonNull PersonaTextView personaTextView2) {
        this.f43635a = personaTextView;
        this.f43636b = personaTextView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11902y m46065a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        PersonaTextView personaTextView = (PersonaTextView) view;
        return new C11902y(personaTextView, personaTextView);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11902y m46066c(@NonNull LayoutInflater layoutInflater) {
        return m46067d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11902y m46067d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36840z, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46065a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersonaTextView getRoot() {
        return this.f43635a;
    }
}
