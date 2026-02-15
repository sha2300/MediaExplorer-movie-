package com.example.mediaexplorer;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mediaexplorer.adapter.MovieAdapter;
import com.example.mediaexplorer.database.AppDatabase;
import com.example.mediaexplorer.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText etSearch;
    MovieAdapter adapter;
    Button btnAllMovies, btnFavorites;
    AppDatabase db;
    List<Movie> movieList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.rvMovies);
        etSearch = findViewById(R.id.etSearch);
        btnAllMovies = findViewById(R.id.btnAllMovies);
        btnFavorites = findViewById(R.id.btnFavorites);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);

        // если база пуста, добавляем фильмы
        if (db.movieDao().getAllMovies().isEmpty()) {
            loadMoviesToDB();
        }

        movieList = db.movieDao().getAllMovies();

        adapter = new MovieAdapter(this, movieList);
        recyclerView.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void afterTextChanged(Editable s) {}
        });

        btnAllMovies.setOnClickListener(v -> adapter.updateList(db.movieDao().getAllMovies()));
        btnFavorites.setOnClickListener(v -> adapter.updateList(db.movieDao().getFavoriteMovies()));
    }

    private void loadMoviesToDB() {
        db.movieDao().insert(new Movie("Горничная", "Милли устраивается прислугой с проживанием к состоятельной семье Винчестер, живущей в загородном особняке. Девушка только что вышла по УДО, и ей необходима эта работа, но находить общий язык с хозяйкой Ниной становится всё сложнее: та заметно не в себе и регулярно к ней цепляется. Зато её супруг Эндрю — само очарование. Мужчина сглаживает любые конфликты и, кажется, положил глаз на Милли", R.drawable.movie1, 7.3, "2025", "Драма,триллер", "Пол Фиг", "https://youtu.be/3nya2qvfrPQ", false));
        db.movieDao().insert(new Movie("Рай под ногами матерей", "5-летний Адил живёт со своей матерью в киргизском селе. Поскольку умственное развитие Адила остановилось на уровне 8-летнего ребёнка он играет и дружит с детьми. Мама Адила заботится о сыне и говорит ему, что он непременно попадет в рай, но Адил не хочет отправляться в рай без своей мамы. Однажды мальчик друг Адила говорит ему, что если отвести маму пешком в священную Мекку, то мама тоже попадет в рай, и Адил решает совершить путешествие", R.drawable.rai, 8.2, "2024", "Драма, приключения", "Руслан Акун", "https://youtu.be/XD5Y0FCHzn8", false));
        db.movieDao().insert(new Movie("Казнить нельзя помиловать", "Ближайшее будущее, Лос-Анджелес. Полицейский Крис Рейвен задержан по обвинению в убийстве своей жены. В течение 90 минут Крис должен доказать свою невиновность продвинутому искусственному интеллекту, который выступает в роли судьи и палача", R.drawable.kazn, 6.9, "2026", "Фантастика, боевик", "Тимур Бекмамбетов", "https://youtu.be/3sJbtlJ1MsI", false));
        db.movieDao().insert(new Movie("На помощь", "Офисная сотрудница Линда ненавидит своего босса Брэдли Престона. Страдающая от его постоянных издевательств девушка находится на грани нервного срыва и уже готова уволиться, но всё же отправляется с ним в командировку. В результате авиакатастрофы единственными выжившими на необитаемом острове оказываются только Линда и её босс.", R.drawable.pomosh, 6.5, "2026", "Триллер", "Сэм Рэйми", "https://youtu.be/j0pYd9CiRX0", false));
        db.movieDao().insert(new Movie("Кыял", "После гибели жены Болот воспитывает дочь Кыял, когда-то победившую рак. Но болезнь возвращается, и времени почти не остаётся. Узнав о её тайном дневнике желаний, Болот решает забрать Кыял из больницы и исполнить каждую её мечту. В путешествие с ними отправляется лучший друг Кыял — Жоки, взрослый парень с расстройством аутистического спектра, который по-своему помогает им пережить боль и заново увидеть ценность каждого дня.", R.drawable.kyal, 7.2, "2025", "Драма", "Бакыт Осмонканов", "https://youtu.be/KaD1LMtb3nI", false));
        db.movieDao().insert(new Movie("Тени прошлого", "Джон был хорошим полицейским. Но ему пришлось слишком много убивать. Прошло время, и теперь Джон - частный сыщик, специализирующийся на розыске людей. Дирк - наемник, за которым охотится Интерпол, ФБР, ЦРУ и Моссад. Он выполняет заказ - ищет древний артефакт Доспехи Аарона, инкрустированные двумя огромными брильянтами. Двум профессионалам придется помериться силами...", R.drawable.teni, 7.3, "2005", "Криминал, триллер", "Уильям Тэннен", "https://youtu.be/ShD2dkhgQiw", false));
    }
}