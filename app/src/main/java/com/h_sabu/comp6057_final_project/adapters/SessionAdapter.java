package com.h_sabu.comp6057_final_project.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.h_sabu.comp6057_final_project.R;

import com.h_sabu.comp6057_final_project.models.Session;

import io.realm.Realm;
import io.realm.RealmResults;

public class SessionAdapter extends RecyclerView.Adapter<SessionAdapter.VH> {

    private final Context context;
    private final Realm realm;
    private final RealmResults<Session> sessions;

    public SessionAdapter(Context context) {
        this.context = context;
        this.realm = Realm.getDefaultInstance();
        this.sessions = realm.where(Session.class).findAll();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.list_item_session, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Session s = sessions.get(position);
        if (s != null) {
            holder.tvSport.setText(s.getSport());
            String info = "Participants: " + s.getParticipantsCount()
                    + "  Time: " + s.getTimeFrame()
                    + "  Gym: " + s.getGymNumber();
            holder.tvInfo.setText(info);
        } else {
            holder.tvSport.setText("");
            holder.tvInfo.setText("");
        }
    }

    @Override
    public int getItemCount() {
        return sessions != null ? sessions.size() : 0;
    }

    /** Call when you're done with the adapter to avoid Realm leaks. */
    public void close() {
        if (!realm.isClosed()) {
            realm.close();
        }
    }

    static class VH extends RecyclerView.ViewHolder {
        final TextView tvSport;
        final TextView tvInfo;

        VH(@NonNull View itemView) {
            super(itemView);
            tvSport = itemView.findViewById(R.id.tvSport);
            tvInfo = itemView.findViewById(R.id.tvSessionInfo);
        }
    }
}
