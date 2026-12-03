@Composable
fun ProdukItem(produk: Produk) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Row(modifier = Modifier.padding(8.dp)) {
            Box(modifier = Modifier.size(80.dp).background(produk.warna))
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(produk.nama)
                Text(produk.harga, color = Color.Gray)
            }
        }
    }
}

@Composable
fun Handson3Screen() {
    LazyColumn {
        items(daftarProdukContoh) { produk -> ProdukItem(produk) }
    }
}