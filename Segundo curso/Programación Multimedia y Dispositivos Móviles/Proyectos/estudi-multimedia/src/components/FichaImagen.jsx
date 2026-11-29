// Tarjeta con una imagen y sus datos
import { Image, StyleSheet, Text, View } from 'react-native';
import { colores } from '../constants/colores';

export default function FichaImagen({ imagen }) {
  // Megapíxeles = ancho × alto / 1 millón
  const megapixeles = (imagen.width * imagen.height) / 1000000;

  return (
    <View style={styles.tarjeta}>
      <Image source={{ uri: imagen.uri }} style={styles.imagen} />
      <Text style={styles.ficha}>
        {imagen.width} × {imagen.height} px · {megapixeles.toFixed(1)} Mpx · {imagen.mimeType}
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
  tarjeta: {
    flex: 1,
  },
  imagen: {
    width: '100%',
    height: 120,
    resizeMode: 'contain',
  },
  ficha: {
    fontSize: 11,
    textAlign: 'center',
    color: colores.textoSuave,
    marginTop: 4,
  },
});
