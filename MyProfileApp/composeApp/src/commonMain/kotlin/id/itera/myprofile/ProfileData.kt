package id.itera.myprofile

data class ProfileData(
    val initials: String,
    val name: String,
    val role: String,
    val location: String,
    val email: String,
    val about: String,
    val skills: List<String>,
    val projects: List<ProfileProject>,
)

data class ProfileProject(
    val title: String,
    val description: String,
    val technologies: List<String>,
)

val sampleProfile = ProfileData(
    initials = "NK",
    name = "Nama Kamu",
    role = "Mahasiswa Informatika",
    location = "Lampung, Indonesia",
    email = "nama.kamu@email.com",
    about = "Saya senang mempelajari teknologi dan membangun aplikasi yang bermanfaat. " +
            "Saat ini saya berfokus pada pengembangan aplikasi mobile dengan Kotlin dan Compose.",
    skills = listOf("Kotlin", "Compose", "UI/UX", "Git", "Figma", "Problem Solving"),
    projects = listOf(
        ProfileProject(
            title = "My Profile App",
            description = "Aplikasi profil sederhana dengan antarmuka yang responsif dan reusable.",
            technologies = listOf("Kotlin", "Compose Multiplatform"),
        ),
        ProfileProject(
            title = "Project Berikutnya",
            description = "Ceritakan aplikasi atau karya lain yang pernah kamu buat di sini.",
            technologies = listOf("Ide", "Kreativitas"),
        ),
    ),
)
