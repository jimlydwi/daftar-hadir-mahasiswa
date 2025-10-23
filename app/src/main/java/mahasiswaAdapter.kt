import android.text.Layout
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarhadirmahasiswa.Mahasiswa
import com.example.daftarhadirmahasiswa.R

class mahasiswaAdapter (val data: List<Mahasiswa>):
    RecyclerView.Adapter<mahasiswaAdapter.MahasiswaViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MahasiswaViewHolder {
        val Layout:View = LayoutInflater.from(parent.context)
            .inflate(R.layout.layout, parent, false)
        return MahasiswaViewHolder(Layout)
    }


    override fun onBindViewHolder(
        holder: MahasiswaViewHolder,
        position: Int
    ) {
        val mahasiswa: Mahasiswa = data[position]
        holder.textViwNIM.text = mahasiswa.nim
        holder.textViewName.text = mahasiswa.nama
        holder.textViewStatus.text = mahasiswa.Status.toString()
    }

    override fun getItemCount(): Int = data.size


    class MahasiswaViewHolder(val row: View) :
        RecyclerView.ViewHolder(row) {

        val textViwNIM: TextView = row.findViewById(R.id.textViewNIM)
        val textViewName: TextView = row.findViewById(R.id.textViewName)
        val textViewStatus: TextView = row.findViewById(R.id.textViewStatus)

    }
}